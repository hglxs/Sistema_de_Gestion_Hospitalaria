package list;
import exceptions.UdelpException;
import nodos.Nodo;

public class LinkedList <T> {
    // === ATRIBUTOS ===
    private Nodo<T> pointer;
    private int size;

    // === GETTERS && SETTERS ===
    // >> get(index): retorna el elemento de la lista en un índice específico
    public T get(int index){
        if(index < 0 || index >= size){
            throw new UdelpException("[<< IndexOutOfBounds >>]");
        }

        return getNodo(index).getDato();
    }

    // >> set(index, element): modifica un elemento de la lista en un índice específico
    public T set(int index, T element){
        if(index < 0 || index >= size){
            throw new UdelpException("[<< IndexOutOfBounds >>]");
        }

        Nodo<T> actual = getNodo(index);
        T aux = actual.getDato();
        actual.setDato(element);

        return aux;
    }

    // === MÉTODOS PÚBLICOS ===
    // >> isEmpty(): determina si la lista enlazada está vacía
    public boolean isEmpty(){
        return pointer == null;
    }

    // >> size(): retorna el tamaño de la lista enlazada
    public int size(){
        return size;
    }

    // >> add(Object): 
    public void add(T object){
        Nodo<T> newNodo = new Nodo<>(object);
        
        if(null != pointer){
            newNodo.setEnlace(pointer);
        } 

        pointer = newNodo;
        size++;
    }

    // >> add(index, Object): enlaza un elemento en una posición determinada
    public void add(int index, T object){
        // Determinar que 'index' esté dentro de los parámetros
        if(index < 0 || index > size){
            throw new UdelpException("[<< IndexOutOfBounds >>]");
        }

        // Caso 1. Si 'index' es igual a 'size' (o la lista está vacía con index == 0)
        if(index == size){
            add(object);
            return;
        }

        // Caso 2. Insertar en cualquier posición entre 0 y size - 1
        Nodo<T> newNodo = new Nodo<T>(object);
        Nodo<T> actual = getNodo(index);

        newNodo.setEnlace(actual.getEnlace());
        actual.setEnlace(newNodo);

        size++;
    }

    // >> remove(index): remueve y retorna el elemento en un índice determinado
    public T remove(int index){
        if(index < 0 || index >= size){
            throw new UdelpException("[<< IndexOutOfBounds >>]");
        }

        T aux;

        // Caso 1. Se elimina el elemento apuntado por 'pointer'
        if(index == size-1){
            aux = pointer.getDato();
            Nodo<T> eliminado = pointer;
            pointer = pointer.getEnlace();
            eliminado.setEnlace(null);

        // Caso 2. Se elimina un elemento intermedio o el último (índice 0)
        } else {
            Nodo<T> anterior = getNodo(index + 1);
            Nodo<T> actual = anterior.getEnlace();
            aux = actual.getDato();

            anterior.setEnlace(actual.getEnlace());
            actual.setEnlace(null);
        }

        size--;
        
        return aux;
    }

    // === MÉTODOS PRIVADOS ===
    private Nodo<T> getNodo(int index){
        Nodo<T> actual = pointer;

        for(int i=size-1; i > index; i--){
            actual = actual.getEnlace();
        }

        return actual;
    }

    // === TO STRING ===
    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        Nodo<T> actual = pointer;

        sb.append("[ ");
        while(actual != null){
            sb.append(actual.getDato().toString()).append(" ");
            actual = actual.getEnlace();
        }
        sb.append("]");

        return sb.toString();
    }
}
