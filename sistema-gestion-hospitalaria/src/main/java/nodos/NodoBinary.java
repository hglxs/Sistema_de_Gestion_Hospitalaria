package nodos;

public class NodoBinary<T> {
    // === ATRIBUTOS ===
    private NodoBinary<T> enlaceDerecha;
    private NodoBinary<T> enlaceIzquierda;
    private T dato;

    // === CONSTRUCTOR ===
    public NodoBinary(T dato){
        this.dato = dato;
    }

    // === GETTERS & SETTERS ===
    // >>> Dato: asignar o mostrar el dato almacenado
    public void setDato(T dato){
        this.dato = dato;
    }
    public T getDato(){
        return dato;
    }

    // >>> Nodo derecha: asignar o mostrar nodo mayor (derecha)
    public void setEnlaceDerecha(NodoBinary<T> enlaceDerecha){
        this.enlaceDerecha = enlaceDerecha;
    }
    public NodoBinary<T> getEnlaceDerecha(){
        return enlaceDerecha;
    }

    // >>> Nodo izquierda: asignar o mostrar nodo menor (izquierda)
    public void setEnlaceIzquierda(NodoBinary<T> enlaceIzquierda){
        this.enlaceIzquierda = enlaceIzquierda;
    }
    public NodoBinary<T> getEnlaceIzquierda(){
        return enlaceIzquierda;
    }

    // === TO STRING ===
    @Override
    public String toString(){
        return String.valueOf(dato);
    }
}
