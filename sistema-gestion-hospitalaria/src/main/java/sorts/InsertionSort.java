package sorts;
import java.util.Scanner;

public class InsertionSort {
    // === VARIABLE GLOBAL ===
    public Scanner sc = new Scanner(System.in);

    // === MAIN DEL PROGRAMA ===
    void main(){
        // Declarar variables
        int[] array;
        int numero;

        // Solicitar datos al usuario
        IO.println("=== ORDENAMIENTO INSERCIÓN ===\n");
        IO.print("Ingresa la cantidad de números que deseas ordenar: ");
        numero = Integer.parseInt(sc.nextLine().trim());

        // Verificar que el número de datos a ingresar sea mayor que cero
        while(numero <= 0){
            System.err.println("\n[ERROR] EL NÚMERO INGRESADO DEBE SER MAYOR QUE CERO... POR FAVOR VUÉLVE A INTENTARLO...");
            IO.print("Ingresa la cantida de números que deseas ordenar: ");
            numero = Integer.parseInt(sc.nextLine().trim());
        }

        // Llamar Método 1: ingresarDatos();
        IO.println("\n>> Ingresar Datos:");
        array = ingresarDatos(numero);

        // Llamar Método 2: mostrarDatos();
        IO.println("\n>> Mostrar Datos Ingresados:");
        mostrarDatos(array);

        // Llamar Método 3: ordenamientoInsercion();
        IO.println("\n>> Ordenando Datos...");
        array = ordenamientoInsercion(array);

        // Llamar Método 2: mostrarDatos();
        IO.println("\n>> Datos Ordenados:");
        mostrarDatos(array);
    }

    // === MÉTODOS ===
    // >> Método 1. ingresarDatos(int)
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

    // >> Método 2. mostrarDatos(int[])
    public void mostrarDatos(int[] array){
        IO.print("[ ");
        for(int i=0; i<array.length; i++){
            IO.print(array[i] + " ");
        }
        IO.print("]\n");
    }

    // >> Método 3. ordenarDatos(int[])
    public int[] ordenamientoInsercion(int[] array){
        int actual, j;
        for(int i=1; i<array.length; i++){
            actual = array[i];
            j = i-1;

            while(j >= 0 && array[j] > actual){
                array[j+1] = array[j];
                j--;
            }

            array[j+1] = actual;
        }

        return array;
    }
    
}
