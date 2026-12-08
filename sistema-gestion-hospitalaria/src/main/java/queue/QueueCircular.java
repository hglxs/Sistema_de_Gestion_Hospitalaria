package queue;

import exceptions.UdelpException;;

public class QueueCircular<T> {
    // ===== ATRIBUTOS =====
    private T[] queue;
    private int size;
    private int front;
    private int rear;

    // ===== CONSTRUCTOR =====
    public QueueCircular(int size){
        this.queue = (T[]) new Object[size];
        this.size = 0;
        front = 0;
        rear = 0;
    }

    // ===== MÉTODOS =====
    // isEmpty: verifica si la cola se encuentra vacía
    public boolean isEmpty(){
        return size == 0;
    }
    
    // isFull: verifica si la cola se encuentra llena
    public boolean isFull(){
        return size == queue.length;
    }

    // size: retorna la cantidad de elementos que se formado
    public int size(){
        return size;
    }

    // enqueue: agrega elementos a la cola siempre y cuando no se encuentre llena la cola
    public void enqueue(T element){
        if(isFull()){
            throw new UdelpException("[!] LA COLA SE ENCUENTRA LLENA...");
        }
        queue[rear] = element;
        rear = (rear + 1) % queue.length;
        size++;
    }

    // dequeue: avanza al siguiente elemento siempre y cuado no se encuentre vacía la cola
    public T dequeue(){
        if(isEmpty()){
            throw new UdelpException("[!] LA COLA SE ENCUENTRA VACÍA...");
        }

        T element = queue[front];
        front = (front + 1) % queue.length;
        size--;

        return element;
    }

    // peek: muestra dónde se encuentran los apuntadores
    public T peek(){
        if(isEmpty()){
            throw new UdelpException("[!] LA COLA SE ENCUENTRA VACÍA");
        }

        return queue[front];
    }

    // toString: imprime la cola en orden
    public String imprimir(){
        StringBuilder s = new StringBuilder();

        int i = front;
        int count = 0;

        while(count < size){
            s.append(queue[i].toString()).append(" < ");
            i = (i + 1) % queue.length;
            count++;
        }

        return s.toString();
    }
}
