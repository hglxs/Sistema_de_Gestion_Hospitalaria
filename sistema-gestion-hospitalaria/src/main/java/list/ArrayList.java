package list;

import exceptions.UdelpException;

public class ArrayList <T> {
    // === ATRIBUTOS ===
    private T[] array;
    private int size;
    private int increment;

    // === CONSTRUCTOR ===
    public ArrayList(int initialCapacity, int increment){
        this.array = (T[]) new Object[initialCapacity];
        this.size = 0;
        this.increment = increment;
    }

    // === GETTERS & SETTERS ===
    // >> get(index): retorna el elemento de la lista en un índice específico
    public T get(int index){
        if(index < 0 || index > size){
            throw new UdelpException("[<< IndexOutOfBounds >>]");
        }

        return array[index];
    }

    // >> set(index, element): modifica un elemento de la lista en un índice específico
    public T set(int index, T element){
        if(index < 0 || index > size){
            throw new UdelpException("[<< IndexOutOfBounds >>]");
        }

        T aux = array[index];
        array[index] = element;

        return aux;
    }

    // === MÉTODOS PÚBLICOS ===
    // >> isEmpty(): determina si la lista se encuentra vacía o no
    public boolean isEmpty(){
        return size == 0;
    }

    // >> size(): retorna el tamaño de la lista
    public int size(){
        return size;
    }
    
    // >> add(element): agrega un elemento al final de la lista y modifica su tamaño
    public void add(T element){
        array[size] = element;
        size++;
        resize();
    }

    // >> add(index, element): agrega un elemento en un índice determinado de la lista, recorriendo los elementos que ya existían a la siguiente posición
    public void add(int index, T element){
        if(index < 0 || index > size){
            throw new UdelpException("[<< IndexOutOfBounds >>]");
        }

        for(int i = size; i > index; i--){
            array[i] = array[i - 1];
        }

        array[index] = element;
        size++;
        resize();
    }

    // >> remove(index): remueve un elemento de un índice determinado de la lista, recorriendo los elementos que ya existían a la posición anterior
    public T remove(int index){
        if(index < 0 || index > size){
            throw new UdelpException("[<< IndexOutOfBounds >>]");
        }

        T aux = array[index];
        for(int i = index; i < size; i++){
            array[i] = array[i + 1];
        }
        size--;

        return aux;
    }

    // >> toString(): recorre toda la lista e imprime los valores almacenados
    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();

        sb.append("[ ");
        for(int i = 0; i < size; i++){
            sb.append(array[i].toString()).append(" ");
        }
        sb.append("]");

        return sb.toString();
    }

    // === MÉTODOS PRIVADOS ===
    // >> resize(): reasigna el tamaño de la lista
    private void resize(){
        if(size == array.length){
            T[] newArray = (T[]) new Object[array.length + increment];
            for(int i=0; i<size; i++){
                newArray[i] = array[i];
            }

            array = newArray;
        }
    }
}
