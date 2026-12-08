package nodos;

public class DobleNodo<T> {
    // === ATRIBUTOS ===
    private DobleNodo<T> izquierda;
    private DobleNodo<T> derecha;
    private T dato;

    // === CONSTRUCTORES ===
    public DobleNodo(){
    }

    public DobleNodo(T dato){
        this.dato = dato;
    }

    // === GETTERS & SETTERS ===
    public DobleNodo<T> getIzquierda(){
        return izquierda;
    }

    public void setIzquierda(DobleNodo<T> izquierda){
        this.izquierda = izquierda;
    }

    public DobleNodo<T> getDerecha(){
        return derecha;
    }

    public void setDerecha(DobleNodo<T> derecha){
        this.derecha = derecha;
    }

    public T getDato(){
        return dato;
    }

    public void setDato(T dato){
        this.dato = dato;
    }

    // === TO STRING ===
    @Override
    public String toString(){
        if(null == derecha){
            return dato + "";
        }

        return dato + " <---> " + derecha.toString();
    }
}
