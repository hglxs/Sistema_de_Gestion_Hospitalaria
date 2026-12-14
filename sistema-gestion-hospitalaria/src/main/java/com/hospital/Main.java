package com.hospital;

import model.Hospital;
import model.Paciente;
import exceptions.UdelpException;
import java.util.Scanner;

public class Main {
    // ===== VARIABLE GLOBAL =====
    public Scanner sc = new Scanner(System.in);

    // ===== MAIN DEL PROGRAMA =====
    void main() {
        String opcion;
        Hospital hospital = new Hospital();

        // -- Precargar datos mínimos de prueba (20 pacientes, 10 consultas, 10 urgencias, 3 especialidades) --
        cargarDatosPrueba(hospital);
        IO.println("\n[INFO] SE CARGARON LOS DATOS INICIALES DE PRUEBA CORRECTAMENTE.");

        do{
            menuOpciones();
            IO.print("\nSelecciona una opción: ");
            if(!sc.hasNextLine()){
                break;   // se cerró la entrada (Ctrl + D)
            }
            opcion = sc.nextLine().trim();

            try {
                switch(opcion){
                    case "01":
                    case "1":
                        opcionRegistrarPaciente(hospital);
                        break;

                    case "02":
                    case "2":
                        IO.println("\n===== PACIENTES REGISTRADOS =====\n");
                        IO.println(hospital.consultarPacientes());
                        break;

                    case "03":
                    case "3":
                        opcionActualizarPaciente(hospital);
                        break;

                    case "04":
                    case "4":
                        opcionEliminarPaciente(hospital);
                        break;

                    case "05":
                    case "5":
                        opcionSolicitarConsultaGeneral(hospital);
                        break;

                    case "06":
                    case "6":
                        opcionRegistrarUrgencia(hospital);
                        break;

                    case "07":
                    case "7":
                        opcionAtenderConsultaGeneral(hospital);
                        break;

                    case "08":
                    case "8":
                        opcionAtenderUrgencia(hospital);
                        break;

                    case "09":
                    case "9":
                        IO.println(hospital.mostrarPacientesEnEspera());
                        break;

                    case "10":
                        opcionConsultarHistorial(hospital);
                        break;

                    case "11":
                        opcionBuscarExpediente(hospital);
                        break;

                    case "12":
                        opcionOrdenarPacientes(hospital);
                        break;

                    case "13":
                        opcionRecorridosArbol(hospital);
                        break;

                    case "14":
                        IO.println(hospital.mostrarEstadisticas());
                        break;

                    case "0":
                        IO.println("\n...[SALIENDO DEL PROGRAMA]...");
                        break;

                    default:
                        IO.println("\n[ERROR] LA OPCIÓN INGRESADA NO EXISTE EN EL MENÚ...\nPOR FAVOR VUÉLVE A INTENTARLO...");
                        break;
                }
            } catch(UdelpException e){
                IO.println("\n" + e.getMessage());
            } catch(Exception e){
                IO.println("\n[ERROR INESPERADO] " + e.getMessage());
            }

        } while(!opcion.equals("0"));
    }

    // ====================================================
    //              MÉTODOS DE INTERACCIÓN (MENÚ)
    // ====================================================

    // >>> MENÚ DE OPCIONES: muestra al usuario las opciones disponibles
    public void menuOpciones(){
        IO.println("\n===== SISTEMA DE GESTIÓN HOSPITALARIA =====\n");
        IO.println("01. Registrar paciente");
        IO.println("02. Consultar pacientes");
        IO.println("03. Actualizar paciente");
        IO.println("04. Eliminar paciente");
        IO.println("05. Solicitar consulta general");
        IO.println("06. Registrar urgencia");
        IO.println("07. Atender consulta general");
        IO.println("08. Atender urgencia");
        IO.println("09. Mostrar pacientes en espera");
        IO.println("10. Consultar historial de atención");
        IO.println("11. Buscar expediente");
        IO.println("12. Ordenar pacientes");
        IO.println("13. Mostrar recorridos del árbol");
        IO.println("14. Mostrar estadísticas");
        IO.println("0.  Salir del programa");
    }

    // >>> 1. Registrar paciente
    private void opcionRegistrarPaciente(Hospital hospital){
        IO.println("\n===== REGISTRO DE PACIENTE =====\n");
        IO.print("Ingresa el nombre del paciente: ");
        String nombre = sc.nextLine();

        int edad = leerEntero("Ingresa la edad del paciente: ");

        IO.print("Ingresa el motivo de la consulta: ");
        String motivo = sc.nextLine();

        String especialidad = menuEspecialidades();
        int prioridad = menuPrioridades();

        Paciente registrado = hospital.registrarPaciente(nombre, edad, motivo, especialidad, prioridad);
        IO.println("\n[PACIENTE REGISTRADO CON ÉXITO]:");
        IO.println(registrado.toString());
    }

    // >>> 3. Actualizar paciente
    private void opcionActualizarPaciente(Hospital hospital){
        IO.println("\n===== ACTUALIZAR PACIENTE =====\n");
        int id = leerEntero("Ingresa el ID del paciente a actualizar: ");

        // -- Verificar existencia antes de solicitar nuevos datos --
        Paciente actual = hospital.buscarExpediente(id);
        IO.println("Datos actuales:" + actual.toString());

        IO.print("\nIngresa el nuevo nombre: ");
        String nombre = sc.nextLine();

        int edad = leerEntero("Ingresa la nueva edad: ");

        IO.print("Ingresa el nuevo motivo de consulta: ");
        String motivo = sc.nextLine();

        String especialidad = menuEspecialidades();
        int prioridad = menuPrioridades();

        Paciente actualizado = hospital.actualizarPaciente(id, nombre, edad, motivo, especialidad, prioridad);
        IO.println("\n[OK] PACIENTE ACTUALIZADO CON ÉXITO:");
        IO.println(actualizado.toString());
    }

    // >>> 4. Eliminar paciente
    private void opcionEliminarPaciente(Hospital hospital){
        IO.println("\n===== ELIMINAR PACIENTE =====\n");
        int id = leerEntero("Ingresa el ID del paciente a eliminar: ");

        Paciente eliminado = hospital.eliminarPaciente(id);
        IO.println("\n[OK] PACIENTE ELIMINADO DEL SISTEMA:");
        IO.println(eliminado.toString());
    }

    // >>> 5. Solicitar consulta general
    private void opcionSolicitarConsultaGeneral(Hospital hospital){
        IO.println("\n===== SOLICITAR CONSULTA GENERAL =====\n");
        int id = leerEntero("Ingresa el ID del paciente: ");

        hospital.solicitarConsultaGeneral(id);
        IO.println("\n[OK] SOLICITUD DE CONSULTA GENERAL REGISTRADA EN LA COLA.");
    }

    // >>> 6. Registrar urgencia
    private void opcionRegistrarUrgencia(Hospital hospital){
        IO.println("\n===== REGISTRAR URGENCIA =====\n");
        int id = leerEntero("Ingresa el ID del paciente: ");
        int prioridad = menuPrioridades();

        hospital.registrarUrgencia(id, prioridad);
        IO.println("\n[OK] URGENCIA REGISTRADA EN LA COLA DE PRIORIDAD.");
    }

    // >>> 7. Atender consulta general
    private void opcionAtenderConsultaGeneral(Hospital hospital){
        IO.println("\n===== ATENDER CONSULTA GENERAL =====\n");
        Paciente atendido = hospital.atenderConsultaGeneral();
        IO.println("[OK] PACIENTE ATENDIDO EN CONSULTA GENERAL:");
        IO.println(atendido.toString());
    }

    // >>> 8. Atender urgencia
    private void opcionAtenderUrgencia(Hospital hospital){
        IO.println("\n===== ATENDER URGENCIA =====\n");
        Paciente atendido = hospital.atenderUrgencia();
        IO.println("[OK] PACIENTE ATENDIDO EN URGENCIAS:");
        IO.println(atendido.toString());
    }

    // >>> 10. Consultar historial de atención
    private void opcionConsultarHistorial(Hospital hospital){
        IO.println("\n===== HISTORIAL DE ATENCIÓN =====\n");
        IO.println("1. Consultar última atención realizada");
        IO.println("2. Consultar historial completo");
        int subOpcion = leerEntero("Selecciona una opción: ");

        if(subOpcion == 1){
            Paciente ultimo = hospital.consultarUltimaAtencion();
            IO.println("\n>>> ÚLTIMA ATENCIÓN REGISTRADA:");
            IO.println(ultimo.toString());
        } else if(subOpcion == 2){
            IO.println("\n>>> HISTORIAL COMPLETO (DE MÁS RECIENTE A MÁS ANTIGUO):");
            IO.println(hospital.consultarHistorial());
        } else {
            IO.println("\n[ERROR] OPCIÓN INVÁLIDA.");
        }
    }

    // >>> 11. Buscar expediente
    private void opcionBuscarExpediente(Hospital hospital){
        IO.println("\n===== BUSCAR EXPEDIENTE =====\n");
        int id = leerEntero("Ingresa el ID del paciente a buscar: ");

        Paciente encontrado = hospital.buscarExpediente(id);
        IO.println("\n[OK] EXPEDIENTE ENCONTRADO:");
        IO.println(encontrado.toString());
    }

    // >>> 12. Ordenar pacientes
    private void opcionOrdenarPacientes(Hospital hospital){
        IO.println("\n===== ORDENAR PACIENTES =====\n");
        IO.println("1. Ordenar por EDAD (Inserción)");
        IO.println("2. Ordenar por EDAD (Selección)");
        IO.println("3. Ordenar por NOMBRE (Inserción)");
        IO.println("4. Ordenar por NOMBRE (Selección)");
        int subOpcion = leerEntero("Selecciona una opción: ");

        Paciente[] ordenados;
        switch(subOpcion){
            case 1:
                ordenados = hospital.ordenarPorEdadInsercion();
                IO.println("\n>>> PACIENTES ORDENADOS POR EDAD (INSERCIÓN):");
                imprimirArregloPacientes(ordenados);
                break;
            case 2:
                ordenados = hospital.ordenarPorEdadSeleccion();
                IO.println("\n>>> PACIENTES ORDENADOS POR EDAD (SELECCIÓN):");
                imprimirArregloPacientes(ordenados);
                break;
            case 3:
                ordenados = hospital.ordenarPorNombreInsercion();
                IO.println("\n>>> PACIENTES ORDENADOS POR NOMBRE (INSERCIÓN):");
                imprimirArregloPacientes(ordenados);
                break;
            case 4:
                ordenados = hospital.ordenarPorNombreSeleccion();
                IO.println("\n>>> PACIENTES ORDENADOS POR NOMBRE (SELECCIÓN):");
                imprimirArregloPacientes(ordenados);
                break;
            default:
                IO.println("\n[ERROR] OPCIÓN INVÁLIDA.");
                break;
        }
    }

    // >>> 13. Mostrar recorridos del árbol
    private void opcionRecorridosArbol(Hospital hospital){
        IO.println("\n===== RECORRIDOS DEL ÁRBOL BINARIO DE BÚSQUEDA =====\n");
        IO.println("1. Preorden (Raíz -> Izquierda -> Derecha)");
        IO.println("2. Inorden  (Izquierda -> Raíz -> Derecha)");
        IO.println("3. Postorden (Izquierda -> Derecha -> Raíz)");
        int subOpcion = leerEntero("Selecciona una opción: ");

        switch(subOpcion){
            case 1:
                IO.println("\n>>> RECORRIDO PREORDEN:\n" + hospital.recorridoPreOrder());
                break;
            case 2:
                IO.println("\n>>> RECORRIDO INORDEN:\n" + hospital.recorridoInOrder());
                break;
            case 3:
                IO.println("\n>>> RECORRIDO POSTORDEN:\n" + hospital.recorridoPostOrder());
                break;
            default:
                IO.println("\n[ERROR] OPCIÓN INVÁLIDA.");
                break;
        }
    }

    // ====================================================
    //              MÉTODOS AUXILIARES
    // ====================================================

    // >>> Leer entero con validación para evitar NumberFormatException
    private int leerEntero(String mensaje){
        while(true){
            try {
                IO.print(mensaje);
                return Integer.parseInt(sc.nextLine().trim());
            } catch(NumberFormatException e){
                IO.println("\n[ERROR] DEBES INGRESAR UN NÚMERO ENTERO VÁLIDO... INTENTA DE NUEVO.");
            }
        }
    }

    // >>> Menú de prioridades
    private int menuPrioridades(){
        IO.println("\nSelecciona la prioridad del paciente [ÚNICAMENTE EL NÚMERO]:");
        IO.println("1. Prioridad ALTA");
        IO.println("2. Prioridad MEDIA");
        IO.println("3. Prioridad BAJA");

        int prioridad = leerEntero("Prioridad: ");
        while(prioridad < 1 || prioridad > 3){
            IO.println("\n[ERROR] LA PRIORIDAD INGRESADA ES INVÁLIDA... POR FAVOR VUÉLVE A INTENTARLO...");
            prioridad = leerEntero("Prioridad (1-3): ");
        }
        return prioridad;
    }

    // >>> Menú de especialidades (3 especialidades base del hospital)
    private String menuEspecialidades(){
        IO.println("\nSelecciona la especialidad [ÚNICAMENTE EL NÚMERO]:");
        IO.println("1. MEDICINA GENERAL");
        IO.println("2. CARDIOLOGÍA");
        IO.println("3. PEDIATRÍA");

        int opcion = leerEntero("Especialidad: ");
        while(opcion < 1 || opcion > 3){
            IO.println("\n[ERROR] ESPECIALIDAD INVÁLIDA... SELECCIONA ENTRE 1 Y 3.");
            opcion = leerEntero("Especialidad (1-3): ");
        }

        if(opcion == 1){
            return "MEDICINA GENERAL";
        } else if(opcion == 2){
            return "CARDIOLOGÍA";
        } else {
            return "PEDIATRÍA";
        }
    }

    // >>> Imprimir arreglo ordenado de pacientes
    private void imprimirArregloPacientes(Paciente[] arreglo){
        for(int i = 0; i < arreglo.length; i++){
            IO.println(arreglo[i].toString());
        }
    }

    // >>> Precarga de datos mínimos para pruebas (20 pacientes, 10 consultas, 10 urgencias, 3 especialidades)
    private void cargarDatosPrueba(Hospital hospital){
        // -- 20 pacientes ficticios en 3 especialidades  --
        hospital.registrarPaciente("ANA MARTÍNEZ", 29, "CHEQUEO ANUAL", "MEDICINA GENERAL", Paciente.PRIORIDAD_BAJA);
        hospital.registrarPaciente("CARLOS LÓPEZ", 54, "DOLOR DE CABEZA", "MEDICINA GENERAL", Paciente.PRIORIDAD_MEDIA);
        hospital.registrarPaciente("SOFÍA RAMÍREZ", 8, "CONTROL DE CRECIMIENTO", "PEDIATRÍA", Paciente.PRIORIDAD_BAJA);
        hospital.registrarPaciente("MIGUEL TORRES", 62, "REVISIÓN DE PRESIÓN", "CARDIOLOGÍA", Paciente.PRIORIDAD_MEDIA);
        hospital.registrarPaciente("LUCÍA FERNÁNDEZ", 34, "GRIPE LEVE", "MEDICINA GENERAL", Paciente.PRIORIDAD_BAJA);
        hospital.registrarPaciente("DIEGO HERNÁNDEZ", 11, "VACUNACIÓN", "PEDIATRÍA", Paciente.PRIORIDAD_BAJA);
        hospital.registrarPaciente("VALERIA GÓMEZ", 47, "PALPITACIONES LEVES", "CARDIOLOGÍA", Paciente.PRIORIDAD_MEDIA);
        hospital.registrarPaciente("JORGE SÁNCHEZ", 40, "DOLOR DE ESPALDA", "MEDICINA GENERAL", Paciente.PRIORIDAD_BAJA);
        hospital.registrarPaciente("ELENA CRUZ", 6, "REVISIÓN DE OÍDO", "PEDIATRÍA", Paciente.PRIORIDAD_MEDIA);
        hospital.registrarPaciente("ROBERTO DÍAZ", 58, "ELECTROCARDIOGRAMA", "CARDIOLOGÍA", Paciente.PRIORIDAD_BAJA);

        hospital.registrarPaciente("FERNANDA RUIZ", 71, "DOLOR TORÁCICO AGUDO", "CARDIOLOGÍA", Paciente.PRIORIDAD_ALTA);
        hospital.registrarPaciente("ALEJANDRO VARGAS", 5, "FIEBRE ALTA 40C", "PEDIATRÍA", Paciente.PRIORIDAD_ALTA);
        hospital.registrarPaciente("PATRICIA MORALES", 38, "FRACTURA DE MUÑECA", "MEDICINA GENERAL", Paciente.PRIORIDAD_MEDIA);
        hospital.registrarPaciente("RICARDO CASTRO", 65, "ARRITMIA SEVERA", "CARDIOLOGÍA", Paciente.PRIORIDAD_ALTA);
        hospital.registrarPaciente("DANIELA ORTIZ", 24, "REACCIÓN ALÉRGICA", "MEDICINA GENERAL", Paciente.PRIORIDAD_MEDIA);
        hospital.registrarPaciente("MATEO SILVA", 9, "DIFICULTAD RESPIRATORIA", "PEDIATRÍA", Paciente.PRIORIDAD_ALTA);
        hospital.registrarPaciente("GABRIELA MENDOZA", 45, "ESGUINCE DE TOBILLO", "MEDICINA GENERAL", Paciente.PRIORIDAD_BAJA);
        hospital.registrarPaciente("HÉCTOR REYES", 51, "CRISIS HIPERTENSIVA", "CARDIOLOGÍA", Paciente.PRIORIDAD_ALTA);
        hospital.registrarPaciente("CAMILA FLORES", 12, "DESHIDRATACIÓN", "PEDIATRÍA", Paciente.PRIORIDAD_MEDIA);
        hospital.registrarPaciente("LUIS NAVARRO", 33, "HERIDA SUPERFICIAL", "MEDICINA GENERAL", Paciente.PRIORIDAD_BAJA);

        // -- 10 consultas generales (primeros 10 pacientes registrados) --
        for(int i = 0; i < 10; i++){
            hospital.solicitarConsultaGeneral(Hospital.IDS_INICIALES[i]);
        }

        // -- 10 urgencias (últimos 10 pacientes): 1 = ALTA, 2 = MEDIA, 3 = BAJA --
        int[] prioridades = {1,1,2,1,2,1,3,1,2,3};
        for(int i = 0; i < 10; i++){
            hospital.registrarUrgencia(Hospital.IDS_INICIALES[10 + i], prioridades[i]);
        }
    }
}