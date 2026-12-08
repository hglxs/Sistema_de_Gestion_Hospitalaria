package nodos;

public class NodoPriority <T, P> {
    //  === ATRIBUTOS ===
    private T dato;
    private P priority;
    private NodoPriority<T, P> enlace;

    // === CONSTRUCTOR ===
    public NodoPriority(T dato, P priority){
        this.dato = dato;
        this.priority = priority;
    }

    // === GETTERS & SETTERS ===
    // >> DATOS:
    public T getDato(){
        return dato;
    }
    public void setDato(T dato){
        this.dato = dato;
    }

    // >> PRIORIDAD:
    public P getPriority(){
        return priority;
    }
    public void setPriority(P priority){
        this.priority = priority;
    }

    // Get Enlace: obetener el enlace del nodo 
    public NodoPriority<T, P> getEnlace(){
        return enlace;
    }
    
    // Set Enlace: darle un nuevo valor al enlace
    public void setEnlace(NodoPriority<T, P> enlace){
        this.enlace = enlace;
    }

    // === TO STRING ===
    @Override
    public String toString() {
        String actual = dato + " (prioridad: " + priority + ")";

        if(null == enlace){
            return actual;
        }
        return actual + " - " + enlace.toString();
    }
}