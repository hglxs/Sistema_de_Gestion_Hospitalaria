package list;
import exceptions.UdelpException;
import nodos.DobleNodo;

public class DoubleLinkedList<T> {
    // === ATRIBUTOS ===
    private DobleNodo<T> pointer;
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

        DobleNodo<T> actual = getNodo(index);
        T aux = actual.getDato();
        actual.setDato(element);

        return aux;
    }

    // === MÉTODOS PÚBLICOS ===
    // >> isEmpty(): determina si la lista doblemente enlazada se encuentra vacía
    public boolean isEmpty(){
        return pointer == null;
    }

    // >> size(): retorna el tamaño de la lista doblemente enlazada
    public int size(){
        return size;
    }

    // >> add(T): enlazar pointer con el nuevo valor
    public void add(T object){
        DobleNodo<T> newNodo = new DobleNodo<>();
        newNodo.setDato(object);

        if(isEmpty()){
            pointer = newNodo;
        } else {
            pointer.setIzquierda(newNodo);
            newNodo.setDerecha(pointer);
            pointer = newNodo;
        }

        size++;
    }

    // add(T, int): enlazar un elemento en una posición determinada; recorrer los demás elementos
    public void add(T object, int index){
        // Determinar si la lista se encuentra vacía o no
        if(index < 0 || index > size){
            throw new UdelpException("[<< IndexOutOfBounds >>]");
        }

        // Caso 1. Si 'index' es igual a 'size', se agrega al inicio y se convierte en el nuevo 'pointer'
        if(index == size){
            add(object);
            return;
        }

        // Caso 2. Insertar en cualquier posición entre 0 y size - 1
        DobleNodo<T> newNodo = new DobleNodo<T>();
        newNodo.setDato(object);

        DobleNodo<T> actual = getNodo(index);
        DobleNodo<T> siguiente = actual.getDerecha();

        newNodo.setIzquierda(actual);
        newNodo.setDerecha(siguiente);
        actual.setDerecha(newNodo);

        // Caso 3. Si no se insertó al final, se enlaza al nodo siguiente
        if(siguiente != null){
            siguiente.setIzquierda(newNodo);
        }
        size++;
    }

    // remove(index): remueve y retorna el elemento de un índice determinado
    public T remove(int index){
        if(index < 0 || index >= size){
            throw new UdelpException("[<< IndexOutOfBounds >>]");
        }

        DobleNodo<T> actual = getNodo(index);
        T aux = actual.getDato();

        // Caso 1. Se elimina el elemento apuntado por 'pointer'
        if(index == size - 1){
            pointer = pointer.getDerecha();

            if(pointer != null){
                pointer.setIzquierda(null);
            }
        // Caso 2. Se elimina un elemento intermedio o el último (indice 0)
        } else {
            DobleNodo<T> anterior = actual.getIzquierda();
            DobleNodo<T> siguiente = actual.getDerecha();

            anterior.setDerecha(siguiente);
            if(siguiente != null){
                siguiente.setIzquierda(anterior);
            }
        }

        // Limpiar las referencias del nodo eliminado
        actual.setIzquierda(null);
        actual.setDerecha(null);

        size--;
        return aux;
    }

    // === TO STRING ===
    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        DobleNodo<T> actual = pointer;

        sb.append("[ ");
        while(actual != null){
            sb.append(actual.getDato()).append(" ");
            actual = actual.getDerecha();
        }
        sb.append("]");

        return sb.toString();
    }

    // === MÉTODOS PRIVADOS ===
    private DobleNodo<T> getNodo(int index){
        DobleNodo<T> actual = pointer;

        for(int i = size - 1; i > index; i--){
            actual = actual.getDerecha();
        }
        return actual;
    }
}
