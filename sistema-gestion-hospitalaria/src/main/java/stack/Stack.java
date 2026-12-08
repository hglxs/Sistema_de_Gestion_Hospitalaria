package stack;

import nodos.Nodo;
import exceptions.UdelpException;

public class Stack <T>{
    // === ATRIBUTOS ===
    private Nodo<T> top;
    private int size;

    // === CONSTRUCTOR ===
    public Stack(){
        top = null;
        size = 0;
    }

    // === MÉTODOS DE LA CLASE 'Stack'
    // size(): determina el tamanño de la pila
    public int size(){
        return size;
    }

    // isEmpty(): valida si la pila se encuentra vacía o no
    public boolean isEmpty(){
        return top == null;
    }

    // peek(): muestra el dato de la cima (top)
    public T peek(){
        if (isEmpty()) {
            throw new UdelpException("[!] PILA VACÍA [!]");
        }
        return top.getDato();
    }

    // push(T dato): agrega el nuevo dato a la pila y lo coloca hasta arriba
    public void push(T dato){
        Nodo<T> nuevo = new Nodo<>(dato);
        if(null != top){
            nuevo.setEnlace(top);
        }

        top = nuevo;
        size++;
    }

    // pop(): retira el último dato agregado a la pila
    public T pop(){
        if(null == top){
            throw new UdelpException("[!] PILA VACÍA [!]");
        }

        T dato = top.getDato();
        top = top.getEnlace();
        size--;
        return dato;
    }

    // toString: muestra la información de las pilas
    @Override
    public String toString(){
        StringBuilder s = new StringBuilder();
        Nodo<T> aux = top;

        while(null != aux){
            s.append(aux.getDato()).append(" ");
            aux = aux.getEnlace();
        }

        return s.toString();
    }
}
