package tree;
import exceptions.UdelpException;
import nodos.NodoBinary;
import java.util.Scanner;

public class BinarySearchTree<T extends Comparable<T>> {
    // === ATRIBUTOS ===
    private NodoBinary<T> raiz;
    private int size;

    // === CONSTRUCTOR ===
    
    // === MÉTODOS DE ACCIÓN ===
    // >>> Empty: determina si el árbol se encuentra vacío o no
    public boolean isEmpty(){
        return size == 0;
    }

    // >>> Size: retorna el tamaño del árbol
    public int size(){
        return size;
    }

    // >>> Add(T dato): agregar el dato al árbol dependiendo de cuatro condiciones:
    //      • Caso 1. Si la 'raíz' se encuentra vacía (null), el 'dato' ingresado se convierte en 'raíz'
    //      • Caso 2. Si el 'dato' es mayor que la raíz, entonces se mueve a la derecha
    //      • Caso 3. Si el 'dato' es menor que la raíz, entonces se mueve a la izquierda
    //      • Caso 4. Si el 'dato' ya existe en el árbol, entonces se ignora y se muestra un mensaje
    public void add(T dato){
        // -- Primer caso --
        if(raiz == null){
            raiz.setDato(dato);
            size++;
            return;
        }

        // Crear 'nuevoNodo' para determinar dónde se debe posicionar
        NodoBinary<T> newNodo = new NodoBinary<T>(dato);

        // -- Recorrer el árbol para cumplir con alguno de los cuatro casos --
        addRecursivo(raiz, dato);
    }

    // >>> Existe(T dato): determinar si 'dato' forma parte del árbol o no
    public boolean existe(T dato){
        // -- Determinar que no se encuentre vacío el árbol --
        if(isEmpty()){
            System.err.println("\n[EL ÁRBOL SE ENCUENTRA VACÍO]");
            return false;
        }

        // -- Recorrer el árbol para buscar 'dato' --
        return existeRecursivo(raiz, dato);
    }

    // === MÉTODOS AUXILIARES ===
    // >>> Recursividad 'add': determinar si el 'nuevoNodo' debe agregarse por la izquierda o por la derecha. 
    //  [NOTA]: El tamaño del árbol sólo crece si 'dato' no forma parte del árbol
    private NodoBinary<T> addRecursivo(NodoBinary<T> actual, T dato){
        // -- Caso base --
        if(actual == null){
            NodoBinary<T> newNodo = new NodoBinary<T>(dato);
            size++;
            return newNodo;
        }

        // -- Caso 1: si 'dato' es mayor que 'actual' --> recorrer por la derecha --
        if(dato.compareTo(actual.getDato()) > 0){
            NodoBinary<T> derecha = actual.getEnlaceDerecha();
            actual.setEnlaceDerecha(addRecursivo(derecha, dato));

        // -- Caso 2: si 'dato' es menor que 'actual' --> recorrer por la izquierda --
        } else if(dato.compareTo(actual.getDato()) < 0){
            NodoBinary<T> izquierda = actual.getEnlaceIzquierda();
            actual.setEnlaceIzquierda(addRecursivo(izquierda, dato));

        // -- Caso 3: si 'dato' es igual que 'actual' --> el dato ya forma parte del árbol y se ignora --
        } else {
            System.err.println("\n[EL DATO INGRESADO YA FORMA PARTE DEL ÁRBOL]");
        }

        return actual;
    }

    // >>> Recursividad 'existe': determinar si 'dato' se encuentra en el árbol
    private boolean existeRecursivo(NodoBinary<T> actual, T dato){
        // -- Caso base --
        if(dato.compareTo(actual.getDato()) == 0){
            System.err.println("\n[EL DATO SE ENCONTRÓ EN EL ÁRBOL]");
            return true;
        }

        if(actual.getDato() == dato){
            return true;
        
        // -- Caso 1: 'dato' es mayor que 'actual' --> recorrer por la derecha --
        } else if(dato.compareTo(actual.getDato()) > 0){
            NodoBinary<T> derecha = actual.getEnlaceDerecha();
            return existeRecursivo(derecha, dato);

        // -- Caso 2: 'dato' es menor que 'actual' --> recorre por la izquierda --
        } else if(dato.compareTo(actual.getDato()) < 0){
            NodoBinary<T> izquierda = actual.getEnlaceIzquierda();
            return existeRecursivo(izquierda, dato);

        // -- Caso 3: 'dato' no existe dentro del árbol binario
        } else {
            return false;
        }
    }
}
