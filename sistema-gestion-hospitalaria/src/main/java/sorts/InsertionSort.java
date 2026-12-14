package sorts;
import java.util.Comparator;
import exceptions.UdelpException;

public class InsertionSort {

    // ====================================================
    //              MÉTODOS DE ORDENAMIENTO
    // ====================================================

    // >>> Ordenamiento por Inserción genérico usando Comparator
    public static <T> T[] ordenar(T[] array, Comparator<T> comparador){
        if(array == null || comparador == null){
            throw new UdelpException("[!] EL ARREGLO O EL COMPARADOR NO PUEDEN SER NULOS [!]");
        }

        T actual;
        int j;

        for(int i = 1; i < array.length; i++){
            actual = array[i];
            j = i - 1;

            while(j >= 0 && comparador.compare(array[j], actual) > 0){
                array[j + 1] = array[j];
                j--;
            }

            array[j + 1] = actual;
        }

        return array;
    }
}