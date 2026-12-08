package queue;

import nodos.NodoPriority;
import exceptions.UdelpException;
import java.util.Comparator;

public class QueuePriority <T, P extends Comparable <P>>{
    // === ATRIBUTOS ===
    private NodoPriority <T, P> front;
    private NodoPriority <T, P> rear;
    private int size;
    private final Comparator<P> COMPARADOR;

    // === CONSTRUCTOR ===
    public QueuePriority(Comparator<P> comparator){
        this.front = null;
        this.rear = null;
        this.size = 0;
        this.COMPARADOR = comparator;
    }

    public QueuePriority(){
        this(Comparator.naturalOrder());
    }

    // === MÉTODOS ===
    // >> isEmpty(): determinar si la cola se encuentra vacía
    public boolean isEmpty(){
        return front == null;
    }

    // >> size(): retornar el tamaño de la cola
    public int size(){
        return size;
    }

    // >> enqueue(): agregar el dato con su prioridad a la cola.
    public void enqueue(T valor, P priority){
        if(priority == null){
            throw new UdelpException("[!] LA PRORIDAD NO PUEDE SER NULA [!]");
        }

        // Crear el nuevo nodo para enlazarlo
        NodoPriority<T, P> nuevoNodo = new NodoPriority<>(valor, priority);

        // · Caso 1: cola vacía
        if(isEmpty()){
            front = nuevoNodo;
            rear = nuevoNodo;

        // · Caso 2: el último tiene prioridad >= a la del nuevo => va al final
        } else if(COMPARADOR.compare(rear.getPriority(), priority) >= 0){
            rear.setEnlace(nuevoNodo);
            rear = nuevoNodo;

        // · Caso 3: el nuevo tiene mayor prioridad => busca su lugar
        } else {
            NodoPriority<T, P> actual = front;
            NodoPriority<T, P> anterior = null;

            while(COMPARADOR.compare(actual.getPriority(), priority) >= 0){
                anterior = actual;
                actual = actual.getEnlace();
            }

            nuevoNodo.setEnlace(actual);

            if(anterior != null){
                anterior.setEnlace(nuevoNodo);
            } else {
                front = nuevoNodo;
            }
        }

        size++;
    }

    // >> dequeue(): retirar el primer elemento de la cola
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

    // >> peekPriority(): mostrar la prioridad del primer dato de la cola
    public P peekPriority(){
        if(isEmpty()){
            throw new UdelpException("[!] LA COLA SE ENCUENTRA VACÍA [!]");
        }

        return front.getPriority();
    }

    // >> peek(): mostrar el primer dato de la cola
    public T peek(){
        if(isEmpty()){
            throw new UdelpException("[!] LA COLA SE ENCUENTRA VACÍA [!]");
        }

        return front.getDato();
    }

    // >> toString(): mostrar todos los elementos enlazados de la cola
    @Override
    public String toString(){
        StringBuilder s = new StringBuilder();
        NodoPriority<T, P> aux = front;

        while (aux != null){
            s.append(aux.getDato()).append(" [P=").append(aux.getPriority()).append("] < ");
            aux = aux.getEnlace();
        }

        return s.toString();
    }
}
