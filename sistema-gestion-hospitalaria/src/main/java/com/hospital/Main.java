package com.hospital;
import model.Hospital;
import java.util.Scanner;

public class Main {
    // === VARIABLE GLOBAL ===
    public Scanner sc = new Scanner(System.in);
    
    // === MAIN DEL PROGRAMA ===
    void main() {
        String opcion;
        Hospital hospital = new Hospital();

        do{
            menuOpciones();
            opcion = sc.nextLine().trim();

            switch(opcion){
                case "1":
                    hospital.registrarPaciente();
                    break;

                case "2":
                    break;
                    
                case "3":
                    break;

                case "4":
                    break;

                case "5":
                    break;

                case "6":
                    break;

                case "7":
                    break;

                case "8":
                    break;

                case "9":
                    break;

                case "10":
                    break;

                case "11":
                    break;

                case "12":
                    break;

                case "13":
                    break;

                case "14":
                    break;

                case "0":
                    IO.println("\n...[SALIENDO DEL PROGRAMA]...");
                    break;

                default:
                    IO.println("\n[ERROR] LA OPCIÓN INGRESADA NO EXISTE EN EL MENÚ...\nPOR FAVOR VUÉLVE A INTENTARLO...");
                    break;
            }

        } while(opcion != "0");
        
    }

    // === MÉTODOS DE ACCIÓN ===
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
}