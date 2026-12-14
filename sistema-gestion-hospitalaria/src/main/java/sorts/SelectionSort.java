package sorts;
import java.util.Comparator;
import exceptions.UdelpException;

public class SelectionSort {

    // ====================================================
    //              MÉTODOS DE ORDENAMIENTO
    // ====================================================

    // >>> Ordenamiento por Selección genérico usando Comparator
    public static <T> T[] ordenar(T[] array, Comparator<T> comparador){
        if(array == null || comparador == null){
            throw new UdelpException("[!] EL ARREGLO O EL COMPARADOR NO PUEDEN SER NULOS [!]");
        }

        int min;
        T aux;

        for(int i = 0; i < array.length - 1; i++){
            min = i;

            for(int j = i + 1; j < array.length; j++){
                if(comparador.compare(array[j], array[min]) < 0){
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