package com.hospital;
import exceptions.UdelpException;
import tree.BinarySearchTree;

public class MainPrueba {
    void main(){
        BinarySearchTree<Integer> miArbol = new BinarySearchTree<Integer>();
        int[] numeros = {50, 30, 70, 20, 40, 60, 80, 10, 35, 65};

        // Métodos con árbol vacío
        int n = numeros.length;

        try{
            IO.println("Raíz del árbol: " + miArbol.raiz());
        }catch(UdelpException e){
            IO.println(e.getMessage());
        }

        for(int i=0; i<n; i++){
            IO.println("Agregando número: " + numeros[i]);
            miArbol.add(numeros[i]);
            IO.println("Size = " + miArbol.size() + "\n");
        }

        IO.println("IN-ORDER: " + miArbol.inOrder());
        IO.println("PRE-ORDER: " + miArbol.preOrder());
        IO.println("POST-ORDER: " + miArbol.postOrder());

        IO.println("\nAgregando número: 30");
        try{
            miArbol.add(30);
        } catch(UdelpException e){
            IO.println(e.getMessage());
        }
        IO.println("Size = " + miArbol.size());

        // Llamadas restantes
        IO.println(miArbol.isEmpty());
        IO.println(miArbol.size());
        IO.println(miArbol.altura());
        IO.println(miArbol.min());
        IO.println(miArbol.max());
        IO.println(miArbol.existe(50));
        IO.println(miArbol.existe(99));
        IO.println("Raíz del árbol: " + miArbol.raiz());

        // Pruebas secuenciales de 'remove'
        IO.println("\nDato a remover: 99");
        miArbol.remove(99);
        IO.println("Size = " + miArbol.size());
        IO.println(miArbol.inOrder());

        IO.println("\nDato a remover: 80");
        miArbol.remove(80);
        IO.println("Size = " + miArbol.size());
        IO.println(miArbol.inOrder());

        IO.println("\nDato a remover: 20");
        miArbol.remove(20);
        IO.println("Size = " + miArbol.size());
        IO.println(miArbol.inOrder());

        IO.println("\nDato a remover: 60");
        miArbol.remove(60);
        IO.println("Size = " + miArbol.size());
        IO.println(miArbol.inOrder());

        IO.println("\nDato a remover: 30");
        miArbol.remove(30);
        IO.println("Size = " + miArbol.size());
        IO.println(miArbol.inOrder());

        IO.println("\nDato a remover: 50");
        miArbol.remove(50);
        IO.println("Size = " + miArbol.size());
        IO.println(miArbol.inOrder());

        IO.println("\nRaíz del árbol: " + miArbol.raiz());
        
    }
}
