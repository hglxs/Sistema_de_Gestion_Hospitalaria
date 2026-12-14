package model;
import java.util.Comparator;
import exceptions.UdelpException;

import list.DoubleLinkedList;
import queue.Queue;
import queue.QueuePriority;
import stack.Stack;
import tree.BinarySearchTree;

import sorts.InsertionSort;
import sorts.SelectionSort;

public class Hospital {
    // ===== ATRIBUTOS =====
    private DoubleLinkedList<Paciente> doubleListHospital;
    private Queue<Paciente> queueHospital;
    private QueuePriority<Paciente, Integer> queuePriorityHospital;
    private Stack<Paciente> stackHospital;
    private BinarySearchTree<Paciente> treeHospital;

    // -- Control de identificadores y estadísticas --
    private int contadorId;
    private int totalAtendidos;
    private int urgenciasAlta;
    private int urgenciasMedia;
    private int urgenciasBaja;

    // -- IDs iniciales en desorden para que el árbol no quede como una lista --
    public static final int[] IDS_INICIALES = {1010,1005,1015,1003,1008,1013,1018,1002,1004,1007,
                                               1009,1012,1014,1017,1019,1001,1006,1011,1016,1020};

    // ===== CONSTRUCTOR =====
    public Hospital(){
        this.doubleListHospital = new DoubleLinkedList<Paciente>();
        this.queueHospital = new Queue<Paciente>();
        // -- reverseOrder() asegura que 1 (ALTA) salga antes que 2 (MEDIA) y 3 (BAJA), respetando llegada en empates --
        this.queuePriorityHospital = new QueuePriority<Paciente, Integer>(Comparator.reverseOrder());
        this.stackHospital = new Stack<Paciente>();
        this.treeHospital = new BinarySearchTree<Paciente>();

        this.contadorId = 0;   // cantidad de IDs ya entregados
        this.totalAtendidos = 0;
        this.urgenciasAlta = 0;
        this.urgenciasMedia = 0;
        this.urgenciasBaja = 0;
    }

    // ====================================================
    //              MÉTODOS DE PACIENTES
    // ====================================================

    // >>> 1. Registrar paciente: valida los datos, asigna un ID único y lo guarda en la lista y en el árbol
    public Paciente registrarPaciente(String nombre, int edad, String motivo, String especialidad, int prioridad){
        validarDatosPaciente(nombre, edad, motivo, especialidad, prioridad);

        validarDuplicado(nombre, edad, -1);

        int nuevoId = contadorId < IDS_INICIALES.length ? IDS_INICIALES[contadorId] : 1001 + contadorId;
        contadorId++;
        Paciente nuevoPaciente = new Paciente(
            nombre.trim().toUpperCase(),
            edad,
            nuevoId,
            motivo.trim().toUpperCase(),
            especialidad.trim().toUpperCase(),
            prioridad,
            Paciente.ESTADO_REGISTRADO
        );

        doubleListHospital.add(nuevoPaciente);
        treeHospital.add(nuevoPaciente);

        return nuevoPaciente;
    }

    // >>> 2. Consultar pacientes: retorna la lista completa de pacientes registrados
    public String consultarPacientes(){
        if(doubleListHospital.isEmpty()){
            return "[!] NO HAY PACIENTES REGISTRADOS EN EL SISTEMA [!]";
        }

        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < doubleListHospital.size(); i++){
            sb.append(doubleListHospital.get(i).toString()).append("\n");
        }
        return sb.toString();
    }

    // >>> 3. Actualizar paciente: modifica los datos del paciente manteniendo su identificador y estado
    public Paciente actualizarPaciente(int id, String nombre, int edad, String motivo, String especialidad, int prioridad){
        validarDatosPaciente(nombre, edad, motivo, especialidad, prioridad);

        Paciente paciente = buscarExpediente(id);
        validarDuplicado(nombre, edad, id);

        if(paciente.existenSolPendientes() && prioridad != paciente.getPrioridad()){
            throw new UdelpException("[!] NO SE PUEDE CAMBIAR LA PRIORIDAD CON UNA SOLICITUD PENDIENTE [!]");
        }

        paciente.setNombre(nombre.trim().toUpperCase());
        paciente.setEdad(edad);
        paciente.setMotivo(motivo.trim().toUpperCase());
        paciente.setEspecialidad(especialidad.trim().toUpperCase());
        paciente.setPrioridad(prioridad);

        return paciente;
    }

    // >>> 4. Eliminar paciente: solo elimina si el paciente existe y NO tiene solicitudes pendientes
    public Paciente eliminarPaciente(int id){
        int indice = buscarIndiceEnLista(id);

        if(indice == -1){
            throw new UdelpException("[!] NO SE ENCONTRÓ NINGÚN PACIENTE CON EL ID: " + id + " [!]");
        }

        Paciente paciente = doubleListHospital.get(indice);

        if(paciente.existenSolPendientes()){
            throw new UdelpException("[!] NO SE PUEDE ELIMINAR AL PACIENTE: TIENE SOLICITUDES PENDIENTES [!]");
        }

        doubleListHospital.remove(indice);
        treeHospital.remove(paciente);

        return paciente;
    }

    // ====================================================
    //          CONSULTAS GENERALES Y URGENCIAS
    // ====================================================

    // >>> 5. Solicitar consulta general: agrega al paciente a la cola FIFO
    public void solicitarConsultaGeneral(int id){
        Paciente paciente = buscarExpediente(id);

        if(paciente.existenSolPendientes()){
            throw new UdelpException("[!] EL PACIENTE YA TIENE UNA SOLICITUD EN ESPERA [!]");
        }

        paciente.setEstado(Paciente.ESTADO_ESPERANDO);
        paciente.incrementarSolPendientes();
        queueHospital.enqueue(paciente);
    }

    // >>> 6. Registrar urgencia: actualiza prioridad y agrega al paciente a la cola de prioridad
    public void registrarUrgencia(int id, int prioridad){
        validarPrioridad(prioridad);
        Paciente paciente = buscarExpediente(id);

        if(paciente.existenSolPendientes()){
            throw new UdelpException("[!] EL PACIENTE YA TIENE UNA SOLICITUD EN ESPERA [!]");
        }

        paciente.setPrioridad(prioridad);
        paciente.setEstado(Paciente.ESTADO_ESPERANDO);
        paciente.incrementarSolPendientes();
        queuePriorityHospital.enqueue(paciente, prioridad);

        // -- Registrar estadística de urgencias por prioridad --
        if(prioridad == Paciente.PRIORIDAD_ALTA){
            urgenciasAlta++;
        } else if(prioridad == Paciente.PRIORIDAD_MEDIA){
            urgenciasMedia++;
        } else {
            urgenciasBaja++;
        }
    }

    // >>> 7. Atender consulta general: saca al frente de la cola FIFO y lo registra en la pila de historial
    public Paciente atenderConsultaGeneral(){
        if(queueHospital.isEmpty()){
            throw new UdelpException("[!] NO HAY CONSULTAS GENERALES PENDIENTES [!]");
        }

        Paciente atendido = queueHospital.dequeue();
        atendido.decrementarSolPendientes();
        atendido.setEstado(Paciente.ESTADO_ATENDIDO);

        stackHospital.push(atendido.copiar());
        totalAtendidos++;

        return atendido;
    }

    // >>> 8. Atender urgencia: saca al paciente con mayor prioridad y lo registra en la pila de historial
    public Paciente atenderUrgencia(){
        if(queuePriorityHospital.isEmpty()){
            throw new UdelpException("[!] NO HAY URGENCIAS PENDIENTES [!]");
        }

        Paciente atendido = queuePriorityHospital.dequeue();
        atendido.decrementarSolPendientes();
        atendido.setEstado(Paciente.ESTADO_ATENDIDO);

        stackHospital.push(atendido.copiar());
        totalAtendidos++;

        return atendido;
    }

    // >>> 9. Mostrar pacientes en espera: muestra la cola de urgencias y la cola de consultas generales
    public String mostrarPacientesEnEspera(){
        StringBuilder sb = new StringBuilder();

        sb.append("\n===== URGENCIAS EN ESPERA (" + queuePriorityHospital.size() + ") =====\n");
        if(queuePriorityHospital.isEmpty()){
            sb.append("[ Sin urgencias en espera ]\n");
        } else {
            sb.append(queuePriorityHospital.toString()).append("\n");
        }

        sb.append("\n===== CONSULTAS GENERALES EN ESPERA (" + queueHospital.size() + ") =====\n");
        if(queueHospital.isEmpty()){
            sb.append("[ Sin consultas generales en espera ]\n");
        } else {
            sb.append(queueHospital.toString()).append("\n");
        }

        return sb.toString();
    }

    // ====================================================
    //      HISTORIAL, EXPEDIENTES Y ORDENAMIENTOS
    // ====================================================

    // >>> 10a. Consultar historial completo de atención (Pila)
    public String consultarHistorial(){
        if(stackHospital.isEmpty()){
            return "[!] EL HISTORIAL DE ATENCIÓN SE ENCUENTRA VACÍO [!]";
        }
        return stackHospital.toString();
    }

    // >>> 10b. Consultar última atención realizada (cima de la Pila)
    public Paciente consultarUltimaAtencion(){
        if(stackHospital.isEmpty()){
            throw new UdelpException("[!] AÚN NO SE HA ATENDIDO A NINGÚN PACIENTE [!]");
        }
        return stackHospital.peek();
    }

    // >>> 11. Buscar expediente por identificador usando el BinarySearchTree
    public Paciente buscarExpediente(int id){
        if(treeHospital.isEmpty()){
            throw new UdelpException("[!] NO HAY EXPEDIENTES REGISTRADOS EN EL ÁRBOL [!]");
        }

        Paciente clave = new Paciente(id);
        Paciente encontrado = treeHospital.buscar(clave);

        if(encontrado == null){
            throw new UdelpException("[!] EXPEDIENTE NO ENCONTRADO PARA EL ID: " + id + " [!]");
        }

        return encontrado;
    }

    // >>> 12a. Ordenar pacientes por EDAD mediante Inserción
    public Paciente[] ordenarPorEdadInsercion(){
        Paciente[] arreglo = obtenerArregloPacientes();
        Comparator<Paciente> porEdad = (p1, p2) -> Integer.compare(p1.getEdad(), p2.getEdad());
        return InsertionSort.ordenar(arreglo, porEdad);
    }

    // >>> 12b. Ordenar pacientes por EDAD mediante Selección
    public Paciente[] ordenarPorEdadSeleccion(){
        Paciente[] arreglo = obtenerArregloPacientes();
        Comparator<Paciente> porEdad = (p1, p2) -> Integer.compare(p1.getEdad(), p2.getEdad());
        return SelectionSort.ordenar(arreglo, porEdad);
    }

    // >>> 12c. Ordenar pacientes por NOMBRE mediante Inserción
    public Paciente[] ordenarPorNombreInsercion(){
        Paciente[] arreglo = obtenerArregloPacientes();
        Comparator<Paciente> porNombre = (p1, p2) -> sinAcentos(p1.getNombre()).compareToIgnoreCase(sinAcentos(p2.getNombre()));
        return InsertionSort.ordenar(arreglo, porNombre);
    }

    // >>> 12d. Ordenar pacientes por NOMBRE mediante Selección
    public Paciente[] ordenarPorNombreSeleccion(){
        Paciente[] arreglo = obtenerArregloPacientes();
        Comparator<Paciente> porNombre = (p1, p2) -> sinAcentos(p1.getNombre()).compareToIgnoreCase(sinAcentos(p2.getNombre()));
        return SelectionSort.ordenar(arreglo, porNombre);
    }

    // ====================================================
    //          RECORRIDOS DEL ÁRBOL Y ESTADÍSTICAS
    // ====================================================

    // >>> 13. Recorridos del árbol binario de búsqueda
    public String recorridoPreOrder(){
        return treeHospital.preOrder();
    }

    public String recorridoInOrder(){
        return treeHospital.inOrder();
    }

    public String recorridoPostOrder(){
        return treeHospital.postOrder();
    }

    // >>> 14. Mostrar estadísticas generales del hospital
    public String mostrarEstadisticas(){
        int pendientesGenerales = queueHospital.size();
        int pendientesUrgencias = queuePriorityHospital.size();
        int totalPendientes = pendientesGenerales + pendientesUrgencias;

        StringBuilder sb = new StringBuilder();
        sb.append("\n===== ESTADÍSTICAS DEL HOSPITAL =====\n");
        sb.append("• Total de pacientes registrados: ").append(doubleListHospital.size()).append("\n");
        sb.append("• Total de atenciones realizadas: ").append(totalAtendidos).append("\n");
        sb.append("• Pacientes en espera (Total): ").append(totalPendientes).append("\n");
        sb.append("   - Consultas generales pendientes: ").append(pendientesGenerales).append("\n");
        sb.append("   - Urgencias pendientes: ").append(pendientesUrgencias).append("\n");
        sb.append("• Urgencias registradas por prioridad:\n");
        sb.append("   - Prioridad ALTA: ").append(urgenciasAlta).append("\n");
        sb.append("   - Prioridad MEDIA: ").append(urgenciasMedia).append("\n");
        sb.append("   - Prioridad BAJA: ").append(urgenciasBaja).append("\n");
        sb.append("=====================================\n");

        return sb.toString();
    }

    // ====================================================
    //              MÉTODOS AUXILIARES
    // ====================================================

    // >>> Copiar elementos de la lista doblemente enlazada a un arreglo para ordenar
    private Paciente[] obtenerArregloPacientes(){
        if(doubleListHospital.isEmpty()){
            throw new UdelpException("[!] NO HAY PACIENTES REGISTRADOS PARA ORDENAR [!]");
        }

        Paciente[] arreglo = new Paciente[doubleListHospital.size()];
        for(int i = 0; i < doubleListHospital.size(); i++){
            arreglo[i] = doubleListHospital.get(i);
        }
        return arreglo;
    }

    // >>> Quitar acentos solo para comparar (la Ñ queda después de la N)
    private String sinAcentos(String texto){
        return texto.replace("Á", "A").replace("É", "E").replace("Í", "I")
                    .replace("Ó", "O").replace("Ú", "U").replace("Ü", "U")
                    .replace("Ñ", "N~");
    }

    // >>> Evitar dos registros con el mismo nombre y edad
    private void validarDuplicado(String nombre, int edad, int idActual){
        for(int i = 0; i < doubleListHospital.size(); i++){
            Paciente p = doubleListHospital.get(i);
            if(p.getIdentificador() != idActual && p.getEdad() == edad
                    && p.getNombre().equalsIgnoreCase(nombre.trim())){
                throw new UdelpException("[!] YA EXISTE ESE PACIENTE CON EL ID: " + p.getIdentificador() + " [!]");
            }
        }
    }

    // >>> Validar datos obligatorios del paciente
    private void validarDatosPaciente(String nombre, int edad, String motivo, String especialidad, int prioridad){
        if(nombre == null || nombre.trim().isEmpty()){
            throw new UdelpException("[!] EL NOMBRE DEL PACIENTE NO PUEDE ESTAR VACÍO [!]");
        }
        for(int i = 0; i < nombre.length(); i++){
            if(Character.isDigit(nombre.charAt(i))){
                throw new UdelpException("[!] EL NOMBRE NO PUEDE CONTENER NÚMEROS [!]");
            }
        }
        if(edad <= 0 || edad > 120){
            throw new UdelpException("[!] LA EDAD INGRESADA NO ES VÁLIDA (DEBE SER ENTRE 1 Y 120) [!]");
        }
        if(motivo == null || motivo.trim().isEmpty()){
            throw new UdelpException("[!] EL MOTIVO DE CONSULTA NO PUEDE ESTAR VACÍO [!]");
        }
        if(especialidad == null || especialidad.trim().isEmpty()){
            throw new UdelpException("[!] LA ESPECIALIDAD NO PUEDE ESTAR VACÍA [!]");
        }
        validarPrioridad(prioridad);
    }

    // >>> Validar rango de prioridad (1 = ALTA, 2 = MEDIA, 3 = BAJA)
    private void validarPrioridad(int prioridad){
        if(prioridad < Paciente.PRIORIDAD_ALTA || prioridad > Paciente.PRIORIDAD_BAJA){
            throw new UdelpException("[!] LA PRIORIDAD DEBE SER 1 (ALTA), 2 (MEDIA) O 3 (BAJA) [!]");
        }
    }

    // >>> Buscar índice de un paciente en DoubleLinkedList por ID
    private int buscarIndiceEnLista(int id){
        for(int i = 0; i < doubleListHospital.size(); i++){
            if(doubleListHospital.get(i).getIdentificador() == id){
                return i;
            }
        }
        return -1;
    }
}