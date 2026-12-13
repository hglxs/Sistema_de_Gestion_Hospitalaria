package model;
import java.util.Scanner;
import java.util.Comparator;
import stack.Stack;
import queue.Queue;
import queue.QueuePriority;
import list.DoubleLinkedList;
// import <arbol_binario> --> SIN CLASE 

public class Hospital {
    // ===== ATRIBUTOS =====
    private Scanner sc = new Scanner(System.in);
    private Queue<Paciente> queueHospital;
    private Stack<Paciente> stackHospital;
    private QueuePriority<Paciente, Integer> queuePriorityHospital;
    private DoubleLinkedList<Paciente> doubleListHospital;

    // ===== CONSTRUCTOR =====
    public Hospital(){
        queueHospital = new Queue<Paciente>();
        stackHospital = new Stack<Paciente>();
        queuePriorityHospital = new QueuePriority<Paciente, Integer>(Comparator.reverseOrder());
        doubleListHospital = new DoubleLinkedList<Paciente>();
    }

    // ====================================================
    //              MÉTODOS DE ACCIÓN
    // ====================================================

    // >>> Registrar paciente: recibe nombre, edad, motivo de consulta, prioridad del paciente
    public void registrarPaciente(){
        IO.println("\n===== REGISTRO DE PACIENTE =====\n");
        IO.print("\nIngresa el nombre del paciente: ");
        String nombre = sc.nextLine().trim().toUpperCase();

        IO.print("Ingresa la edad del paciente: ");
        int edad = Integer.parseInt(sc.nextLine().trim());

        IO.println("Ingresa el motivo de la consulta: ");
        String motivo = sc.nextLine().trim().toUpperCase();

        IO.println("Ingresa la especialidad: ");
        String especialidad = sc.nextLine().trim().toUpperCase();

        IO.println("Selecciona la prioridad del paciente [ÚNICAMENTE EL NÚMERO]");
        int prioridad = menuPrioridades();

        // Crear 'nuevo Paciente' y almacenar la información
        Paciente nuevoPaciente = new Paciente(nombre, edad, 123, motivo, especialidad, prioridad, "REGISTRADO");

        queueHospital.enqueue(nuevoPaciente);
        queuePriorityHospital.enqueue(nuevoPaciente, prioridad);
        stackHospital.push(nuevoPaciente);
        doubleListHospital.add(nuevoPaciente);
    }

    // >>> 

    // === MÉTODOS AUXILIARES ===
    // >>> Menú de prioridades: 
    public int menuPrioridades(){
        IO.println("1. Prioridad ALTA");
        IO.println("2. Prioridad MEDIA");
        IO.println("3. Prioridad BAJA");
        int prioridad = Integer.parseInt(sc.nextLine().trim());

        while(prioridad < 1 || prioridad > 3){
            System.err.println("\n[ERROR] LA PRIORIDAD INGRESADA ES INVÁLIDA... POR FAVOR VUÉLVE A INTENTARLO...");
            IO.println("1. Prioridad ALTA");
            IO.println("2. Prioridad MEDIA");
            IO.println("3. Prioridad BAJA");
            prioridad = Integer.parseInt(sc.nextLine().trim());
        }

        return prioridad;
    }
}
