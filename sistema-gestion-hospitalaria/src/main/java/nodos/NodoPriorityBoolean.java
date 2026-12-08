package nodos;

public class NodoPriorityBoolean <T> {
    //  === ATRIBUTOS ===
    private T dato;
    private NodoPriorityBoolean<T> enlace;
    private Boolean priority;

    // === CONSTRUCTOR ===
    public NodoPriorityBoolean(T dato, Boolean priority){
        this.dato = dato;
        this.priority = priority;
    }

    // === GETTERS & SETTERS ===
    public T getDato(){
        return dato;
    }

    public void setDato(T dato){
        this.dato = dato;
    }

    public Boolean getPriority(){
        return priority;
    }

    public void setPriority(Boolean priority){
        this.priority = priority;
    }

    // Get Enlace: obetener el enlace del nodo 
    public NodoPriorityBoolean<T> getEnlace(){
        return enlace;
    }

    // Set Enlace: darle un nuevo valor al enlace
    public void setEnlace(NodoPriorityBoolean<T> enlace){
        this.enlace = enlace;
    }

    // === TO STRING ===
    @Override
    public String toString() {
        if(null == enlace){
            return dato + "";
        }
        return dato + " - " + enlace.toString();
    }
}
