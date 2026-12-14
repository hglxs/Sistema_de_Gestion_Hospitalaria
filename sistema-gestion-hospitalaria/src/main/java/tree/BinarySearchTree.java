package tree;
import exceptions.UdelpException;
import nodos.NodoBinary;

public class BinarySearchTree<T extends Comparable<T>> {
    // ===== ATRIBUTOS =====
    private NodoBinary<T> raiz;
    private int size;

    // ===== CONSTRUCTOR =====
    public BinarySearchTree(){
        this.raiz = null;
        this.size = 0;
    }
    
    // ====================================================
    //              MÉTODOS DE ACCIÓN 
    // ====================================================

    // >>> Empty: determinar si el árbol se encuentra vacío o no
    public boolean isEmpty(){
        return size == 0;
    }

    // >>> Size: retornar el tamaño del árbol
    public int size(){
        return size;
    }

    // >>> Raiz: retornar el dato de la raíz del árbol
    public T raiz(){
        if(isEmpty()){
            throw new UdelpException("[ NULL ]");
        } else {
            return raiz.getDato();
        }
    }

    // >>> Add(T dato): agregar el dato al árbol dependiendo de cuatro condiciones:
    //      • Caso 1. Si la 'raíz' se encuentra vacía (null), el 'dato' ingresado se convierte en 'raíz'
    //      • Caso 2. Si el 'dato' es mayor que la raíz, entonces se mueve a la derecha
    //      • Caso 3. Si el 'dato' es menor que la raíz, entonces se mueve a la izquierda
    //      • Caso 4. Si el 'dato' ya existe en el árbol, entonces se ignora y se muestra un mensaje
    public void add(T dato){
        // -- Primer caso --
        if(dato == null){
            throw new UdelpException("[<< EL DATO INGRESADO NO PUEDE SER NULO >>]");
        }

        // -- Recorrer el árbol para cumplir con alguno de los cuatro casos --
        raiz = addRecursivo(raiz, dato);
    }

    // >>> Existe(T dato): determinar si 'dato' forma parte del árbol o no
    public boolean existe(T dato){
        // -- Determinar que no se encuentre vacío el árbol --
        if(isEmpty()){
            System.err.println("[ERROR]... EL ÁRBOL SE ENCUENTRA VACÍO...");
            return false;
        }

        // -- Recorrer el árbol para buscar 'dato' --
        return existeRecursivo(raiz, dato);
    }

    // >>> Remove(T dato): buscar 'dato' dentro del árbol y removerlo
    public void remove(T dato){
        // Determinar si el árbol está vacío o no
        if(dato == null){
            throw new UdelpException("[<< EL DATO INGRESADO NO PUEDE SER NULO >>]");
        }

        // -- Recorrer el árbol para determinar si existe 'dato' y eliminarlo --
        raiz = removeRecursivo(raiz, dato);
    }

    // >>> Minimo(): retornar el valor mínimo de todo el árbol
    public T min(){
        // Determinar que el árbol NO se encuentre vacío
        if(!isEmpty()){
            T min = minRecursivo(raiz);
            return min;

        // Lanzar 'exception' en caso de estar vacío
        } else {
            throw new UdelpException("[ERROR]... EL ÁRBOL SE ENCUENTRA VACÍO...");
        }
    }

    // >>> Máximo(): retorna el valor máximo de todo el árbol
    public T max(){
        // Determinar que el árbol NO se encuentre vacío
        if(!isEmpty()){
            T max = maxRecursivo(raiz);
            return max;

        // Lanzar 'exception' en caso de estar vacío
        } else {
            throw new UdelpException("[ERROR]... EL ÁRBOL SE ENCUENTRA VACÍO...");
        }
    }

    // >>> Altura(): retorna la altura del árbol
    public int altura(){
        // Determinar y retornar 'altura'
        int altura = alturaRecursivo(raiz);
        return altura;
    }

    // >>> Buscar(T dato): busca 'dato' en el árbol y retorna el objeto almacenado (o null si no existe)
    public T buscar(T dato){
        if(isEmpty() || dato == null){
            return null;
        }
        return buscarRecursivo(raiz, dato);
    }

    // >>> To String(): imprimir el árbol usando el ordenamiento 'inOrder()'
    @Override
    public String toString(){
        return inOrder();
    }

    // ====================================================
    //              MÉTODOS DE ORDENAMIENTO
    // ====================================================

    // >>> In-Order(): retornar una cadena de texto con los elementos ordenados de menor a mayor (izquierda --> raíz --> derecha)
    public String inOrder(){
        // Determinar si el árbol se encuentra vacío
        if(isEmpty()){
            return "[ ]";

        // Instanciar 'sb' como "StringBuilder" y llamar al método recursivo correspondiente
        } else {
            StringBuilder sb = new StringBuilder();
            inOrderRecursivo(raiz, sb);

            return "[ " + sb.toString().trim() + " ]";
        }
    }

    // >>> Pre-Order(): retornar una cadena de texto con la jerarquía desde arriba (raíz --> izquierda --> derecha)
    public String preOrder(){
        // Determinar si el árbol se encuentra vacío
        if(isEmpty()){
            return "[ ]";
            
        // Instanciar 'sb' como "StringBuilder" y llamar al método recursivo correspondiente
        } else {
            StringBuilder sb = new StringBuilder();
            preOrderRecursivo(raiz, sb);

            return "[ " + sb.toString().trim() + " ]";
        }
    }

    // >>> Post-Order(): retornar una cadena de texto con los elementos ordenados desde los 'hijos' hasta la 'raíz' (izquierda --> derecha --> raíz)
    public String postOrder(){
        // Determinar si el árbol se encuentra vacío
        if(isEmpty()){
            return "[ ]";

        // Instanciar 'sb' como "StringBuilder" y llamar al método recursivo correspondiente
        } else {
            StringBuilder sb = new StringBuilder();
            postOrderRecursivo(raiz, sb);

            return "[ " + sb.toString().trim() + " ]";
        }
    }

    // ====================================================
    //              MÉTODOS AUXILIARES 
    // ====================================================

    // >>> Recursividad 'add': determinar si el 'nuevoNodo' debe agregarse por la izquierda o por la derecha. 
    //  [NOTA]: El tamaño del árbol sólo crece si 'dato' no forma parte del árbol
    private NodoBinary<T> addRecursivo(NodoBinary<T> actual, T dato){
        // -- Caso base --
        if(actual == null){
            NodoBinary<T> newNodo = new NodoBinary<T>(dato);
            size++;
            return newNodo;
        }

        // -- Caso 1: si 'dato' es mayor que 'actual' --> recorrer por la derecha --
        if(dato.compareTo(actual.getDato()) > 0){
            NodoBinary<T> derecha = actual.getEnlaceDerecha();
            actual.setEnlaceDerecha(addRecursivo(derecha, dato));

        // -- Caso 2: si 'dato' es menor que 'actual' --> recorrer por la izquierda --
        } else if(dato.compareTo(actual.getDato()) < 0){
            NodoBinary<T> izquierda = actual.getEnlaceIzquierda();
            actual.setEnlaceIzquierda(addRecursivo(izquierda, dato));

        // -- Caso 3: si 'dato' es igual que 'actual' --> el dato ya forma parte del árbol y se ignora --
        } else {
            System.err.println("[EL DATO INGRESADO YA FORMA PARTE DEL ÁRBOL]");
        }

        return actual;
    }

    // >>> Recursividad 'existe': determinar si 'dato' se encuentra en el árbol
    private boolean existeRecursivo(NodoBinary<T> actual, T dato){
        // -- Caso base --
        if(actual == null){
            return false;
        }

        // Almacenar la comparación
        int comparacion = dato.compareTo(actual.getDato());

        // -- Caso 1: 'dato' coincide con 'actual'
        if(comparacion == 0){
            return true;

        // -- Caso 2: 'dato' es mayor que 'actual' --> recorre por la derecha --
        } else if(comparacion > 0){
            NodoBinary<T> derecha = actual.getEnlaceDerecha();
            return existeRecursivo(derecha, dato);

        // -- Caso 3: 'dato' es menor que 'actual' --> recorre por la izquierda --
        } else {
            NodoBinary<T> izquierda = actual.getEnlaceIzquierda();
            return existeRecursivo(izquierda, dato);
        }
    }

    // >>> Recursividad 'remove': buscar en el árbol 'dato', removerlo y reacomodar su estructura
    private NodoBinary<T> removeRecursivo(NodoBinary<T> actual, T dato){
        // -- Caso base --
        if(actual == null){
            return null;

        // -- Caso recursivo --
        } else {
            // Almacenar la comparación
            int comparacion = dato.compareTo(actual.getDato());

            // -- Caso 1: recorrido por la derecha (mayor) --
            if(comparacion > 0){
                NodoBinary<T> derecha = actual.getEnlaceDerecha();
                actual.setEnlaceDerecha(removeRecursivo(derecha, dato));

            // -- Caso 2: recorrido por la izquierda (menor) --
            } else if(comparacion < 0){
                NodoBinary<T> izquierda = actual.getEnlaceIzquierda();
                actual.setEnlaceIzquierda(removeRecursivo(izquierda, dato));

            // -- Caso 3: 'dato' encontrado en el árbol. Determinar tres casos posibles --
            //      • Sin hijos: ambos enlaces son 'null'
            //      • Un hijo: determinar si se encuentra del lado 'derecho' o 'izquierdo'
            //      • Dos hijos: 
            } else {
                // • Sin hijos
                if(actual.getEnlaceDerecha() == null && actual.getEnlaceIzquierda() == null){
                    size--;
                    return null; 

                // • Hijo 'izquierdo'
                } else if(actual.getEnlaceDerecha() == null){
                    size--;
                    return actual.getEnlaceIzquierda();

                // • Hijo 'derecho'
                } else if(actual.getEnlaceIzquierda() == null){
                    size--;
                    return actual.getEnlaceDerecha();

                // • Dos hijos
                } else {
                    T sucesor = minRecursivo(actual.getEnlaceDerecha());
                    actual.setDato(sucesor);
                    actual.setEnlaceDerecha(removeRecursivo(actual.getEnlaceDerecha(), sucesor));
                }
            }

            return actual;
        }
    }

    // >>> Recursividad 'min': buscar el valor mínimo dentro del árbol
    private T minRecursivo(NodoBinary<T> actual){
        // Almacenar nodo por la izquierda
        NodoBinary<T> izquierda = actual.getEnlaceIzquierda();

        // -- Caso base --
        if(izquierda == null){
            return actual.getDato();

        // -- Caso recursivo --
        } else {
            return minRecursivo(izquierda);
        }
        
    }

    // >>> Recursividad 'max': buscar el valor máximo dentro del árbol
    private T maxRecursivo(NodoBinary<T> actual){
        // Almacenar nodo por la derecha
        NodoBinary<T> derecha = actual.getEnlaceDerecha();

        // -- Caso base --
        if(derecha == null){
            return actual.getDato();

        // -- Caso recursivo --
        } else {
            return maxRecursivo(derecha);
        }
    }
    
    // >>> Recursividad 'altura': buscar el nodo más 'profundo' del árbol
    private int alturaRecursivo(NodoBinary<T> actual){
        // -- Caso base --
        if(actual == null){
            return 0;

        // -- Caso recursivo --
        } else {
            // • Recorrer nodo 'izquierdo'
            int izquierda = alturaRecursivo(actual.getEnlaceIzquierda());
            
            // • Recorrer nodo 'derecho'
            int derecha = alturaRecursivo(actual.getEnlaceDerecha());

            // • Comparar ambos nodos y determinar el valor de retorno
            if(izquierda > derecha){
                return izquierda + 1;
            } else {
                return derecha + 1;
            }
        }
    }

    // >>> Recursividad 'inOrder': recorrer árbol de la forma 'izquierda' --> 'raíz' --> 'derecha'
    private void inOrderRecursivo(NodoBinary<T> actual, StringBuilder sb){
        // -- Caso base --
        if(actual == null){
            return;

        // -- Caso recursivo --
        } else {
            inOrderRecursivo(actual.getEnlaceIzquierda(), sb);
            sb.append(actual.getDato()).append(" ");
            inOrderRecursivo(actual.getEnlaceDerecha(), sb);
        }
    }

    // >>> Recursividad 'preOrder': recorrer árbol de la forma 'raíz' --> 'izquierda' --> 'derecha'
    private void preOrderRecursivo(NodoBinary<T> actual, StringBuilder sb){
        // -- Caso base --
        if(actual == null){
            return;

        // -- Caso recursivo --
        } else {
            sb.append(actual.getDato()).append(" ");
            preOrderRecursivo(actual.getEnlaceIzquierda(), sb);
            preOrderRecursivo(actual.getEnlaceDerecha(), sb);
        }
    }

    // >>> Recursividad 'postOrder': recorrer árbol de la forma 'izquierda' --> 'derecha' --> 'raíz'
    private void postOrderRecursivo(NodoBinary<T> actual, StringBuilder sb){
        // -- Caso base --
        if(actual == null){
            return;

        // -- Caso recursivo --
        } else {
            postOrderRecursivo(actual.getEnlaceIzquierda(), sb);
            postOrderRecursivo(actual.getEnlaceDerecha(), sb);
            sb.append(actual.getDato()).append(" ");
        }
    }

    // >>> Recursividad 'buscar': localizar y retornar el dato coincidente
    private T buscarRecursivo(NodoBinary<T> actual, T dato){
        // -- Caso base --
        if(actual == null){
            return null;
        }

        int comparacion = dato.compareTo(actual.getDato());

        // -- Caso 1: 'dato' coincide con 'actual' --
        if(comparacion == 0){
            return actual.getDato();

        // -- Caso 2: 'dato' es mayor que 'actual' --> recorre por la derecha --
        } else if(comparacion > 0){
            return buscarRecursivo(actual.getEnlaceDerecha(), dato);

        // -- Caso 3: 'dato' es menor que 'actual' --> recorre por la izquierda --
        } else {
            return buscarRecursivo(actual.getEnlaceIzquierda(), dato);
        }
    }
}
