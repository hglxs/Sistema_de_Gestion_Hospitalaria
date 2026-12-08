package queue;
import exceptions.UdelpException;
import nodos.Nodo;

public class Queue <T> {
    // ATRIBUTOS
    private Nodo<T> front;
    private Nodo<T> rear;
    private int size;

    // CONSTRUCTOR
    public Queue(){
        this.front = null;
        this.rear = null;
        this.size = 0;
    }

    // isEmpty() --> está vacía o no la cola
    public boolean isEmpty(){
        return front == null;
    }

    // size() --> tamaño de la cola
    public int size(){
        return size;
    }

    // enqueue() --> agreagar al final de la cola
    public void enqueue(T valor){
        Nodo<T> nuevo = new Nodo<>(valor);

        if(isEmpty()){
            front = nuevo;
            rear = nuevo;
        } else {
            rear.setEnlace(nuevo);
            rear = nuevo;
        }
        size++;
    }

    // dequeue() --> recorrer la cola de atrás hacia enfrente
    public T dequeue(){
        if(isEmpty()){
            throw new UdelpException("[!] LA COLA SE ENCUENTRA VACÍA [!]");
        }

        T valor = front.getDato();
        front = front.getEnlace();
        size--;

        if(null == front){
            rear = null;
        }

        return valor;
    }

    // peek() --> solicitar el elemento del frente
    public T peek(){
        if(isEmpty()){
            throw new UdelpException("[!] LA COLA SE ENCUENTRA VACÍA [!]");
        }

        return front.getDato();
    }

    // toString() --> 
    public String toString(){
        StringBuilder s = new StringBuilder();
        Nodo<T> aux = front;

        while (aux != null){
            s.append(aux.getDato()).append(" < \n");
            aux = aux.getEnlace();
        }

        return s.toString();
    }
}
