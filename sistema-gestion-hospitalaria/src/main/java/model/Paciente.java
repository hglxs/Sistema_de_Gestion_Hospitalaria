package model;

public class Paciente implements Comparable<Paciente> {
    // === CONSTANTES ===
    public static final int PRIORIDAD_ALTA = 1;
    public static final int PRIORIDAD_MEDIA = 2;
    public static final int PRIORIDAD_BAJA = 3;

    public static final String ESTADO_REGISTRADO = "REGISTRADO";
    public static final String ESTADO_ESPERANDO = "EN ESPERA";
    public static final String ESTADO_ATENDIDO = "ATENDIDO";

    // === ATRIBUTOS ===
    private String nombre;
    private int edad;
    private int identificador;
    private String motivo;
    private String especialidad;
    private int prioridad;
    private String estado;
    private int solPendientes;

    // === CONSTRUCTOR ===
    public Paciente(String nombre, int edad, int identificador, String motivo, String especialidad, int prioridad, String estado){
        this.nombre = nombre;
        this.edad = edad;
        this.identificador = identificador;
        this.motivo = motivo;
        this.especialidad = especialidad;
        this.prioridad = prioridad;
        this.estado = estado;
        this.solPendientes = 0;
    }

    public Paciente(int identificador){
        this.identificador = identificador;
    }

    // === GETTERS & SETTERS ===
    // >> NOMBRE <<
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public String getNombre(){
        return nombre;
    }

    // >> EDAD <<
    public void setEdad(int edad){
        this.edad = edad;
    }
    public int getEdad(){
        return edad;
    }

    // >> IDENTIFICADOR <<
    public int getIdentificador(){
        return identificador;
    }

    // >> MOTIVO DE CONSULTA <<
    public void setMotivo(String motivo){
        this.motivo = motivo;
    }
    public String getMotivo(){
        return motivo;
    }

    // >> ESPECIALIDAD <<
    public void setEspecialidad(String especialidad){
        this.especialidad = especialidad;
    }
    public String getEspecialidad(){
        return especialidad;
    }

    // >> PRIORIDAD <<
    public void setPrioridad(int prioridad){
        this.prioridad = prioridad;
    }
    public int getPrioridad(){
        return prioridad;
    }
    public String getPrioridadTexto(){
        if(prioridad == PRIORIDAD_ALTA){
            return "ALTA";
        } else if(prioridad == PRIORIDAD_MEDIA){
            return "MEDIA";
        } else {
            return "BAJA";
        }
    }

    // >> ESTADO <<
    public void setEstado(String estado){
        this.estado = estado;
    }
    public String getEstado(){
        return estado;
    }

    // >> SOLICITUDES PENDIENTES <<
    public int getSolPendientes(){
        return solPendientes;
    }
    public void incrementarSolPendientes(){
        solPendientes++;
    }
    public void decrementarSolPendientes(){
        if(solPendientes > 0){
            solPendientes--;
        } else {
            System.err.println("[NO HAY MÁS PACIENTES]");
        }
    }
    public boolean existenSolPendientes(){
        return solPendientes > 0;
    }

    // >>> Copia del paciente tal como estaba al ser atendido (para el historial)
    public Paciente copiar(){
        return new Paciente(nombre, edad, identificador, motivo, especialidad, prioridad, estado);
    }

    // === MÉTODOS DE COMPARACIÓN ===
    // >>> Compare To(): comparar los pacientes por identificador único
    @Override
    public int compareTo(Paciente otro){
        return Integer.compare(this.identificador, otro.getIdentificador());
    }

    // >>> Equals(): determinar si dos pacientes son el mismo de acuerdo con su identificador único
    @Override
    public boolean equals(Object obj){
        if(this == obj){
            return true;
        }

        if(obj == null || !(obj instanceof Paciente)){
           return false;
        }

        Paciente otro = (Paciente) obj;
        return this.identificador == otro.getIdentificador();
    }

    // >>> hashCode(): debe ser coherente con equals()
    @Override
    public int hashCode(){
        return identificador;
    }

    // === TO STRING ===
    @Override
    public String toString(){
        return "\n------------------------------------------------------------------------\nNOMBRE DEL PACIENTE: " + nombre + "\nEDAD: " + edad + " AÑOS\nIDENTIFICADOR: " + identificador + "\nMOTIVO DE CONSULTA: " + motivo + "\nESPECIALIDAD: " + especialidad + "\nPRIORIDAD: " + getPrioridadTexto() + "\nESTADO: " + estado + "\n";
    }
}