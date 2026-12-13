package sorts;
import java.util.Scanner;

public class SelectionSort {
    // === VARIABLE GLOBAL ===
    public Scanner sc = new Scanner(System.in);

    // === MAIN ===
    void main(){
        // Declarar variables
        int[] array;
        int numero;

        // Solicitar datos al usuario
        IO.println("=== ORDENAMIENTO SELECCIÓN ===\n");
        IO.print("Ingresa la cantidad de números que deseas ordenar: ");
        numero = Integer.parseInt(sc.nextLine().trim());

        // Verificar que el número de datos a ingresar sea mayor que cero
        while(numero <= 0){
            System.err.println("\n[ERROR] EL NÚMERO INGRESADO DEBE SER MAYOR QUE CERO... POR FAVOR VUÉLVE A INTENTARLO...");
            IO.print("Ingresa la cantida de números que deseas ordenar: ");
            numero = Integer.parseInt(sc.nextLine().trim());
        }

        // Llamar Método 1: ingresarDatos(int)
        IO.println("\n>> Ingresar Datos:");
        array = ingresarDatos(numero);

        // Llamar Método 2: mostrarDatos(int[])
        IO.println("\n>> Datos Ingresados:");
        mostrarDatos(array);

        // Llamar Método 3: ordenamientoSeleccion(int[])
        IO.println("\n>> Ordenando Datos...");
        array = ordenamientoSeleccion(array);

        // Llamar Método 2: mostrarDatos(int[])
        IO.println("\n>> Datos Ordenados:");
        mostrarDatos(array);
    }

    // === MÉTODOS ===
    // >> Método 1. ingresarDatos(numero): 
    public int[] ingresarDatos(int numero){
        int[] aux = new int[numero];
        int dato;

        for(int i=0; i<numero; i++){
            IO.print("Ingresa el dato #" + (i+1) + ": ");
            dato = Integer.parseInt(sc.nextLine().trim());
            aux[i] = dato;
        }

        return aux;
    }

    // >> Método 2. mostrarDatos()
    public void mostrarDatos(int[] array){
        IO.print("[ ");
        for(int i=0;i<array.length; i++){
            IO.print(array[i] + " ");
        }
        IO.print("]\n");
    }

    // >> Método 3. ordenamientoSeleccion()
    public int[] ordenamientoSeleccion(int[] array){
        int min, aux;

        for(int i=0; i<array.length-1; i++){
            min = i;

            for(int j=i+1; j<array.length; j++){
                if(array[j] < array[min]){
                    min = j; 
                }
            }

            aux = array[i];
            array[i] = array[min];
            array[min] = aux;
        }

        return array;
    }
}
