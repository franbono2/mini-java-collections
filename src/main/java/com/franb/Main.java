package com.franb;

import com.franb.collections.CollectionsPractice;
import com.franb.collections.MyArrayList;
import com.franb.streams.StreamPractice;
import com.franb.collections.AdvancedCollectionsPractice;

public class Main {

    public static void main(String[] args) {
        System.out.println("====== INICIANDO PRÁCTICAS - CORE AVANZADO ======\n");

        // 1. Probando nuestra colección custom
        System.out.println("--- PRÁCTICA DE COLLECTIONS & GENERICS ---");
        MyArrayList<String> temas = new MyArrayList<>();
        temas.add("Java Internals");
        temas.add("Type Erasure (Generics)");
        temas.add("Custom Iterators");

        System.out.println("Tamaño de mi colección: " + temas.size());

        // Gracias a que implementamos la interfaz Iterable, podemos usar el bucle for-each
        for (String tema : temas) {
            System.out.println("- " + tema);
        }
        System.out.println();

        // 2. Probando pipelines complejos con Streams
        StreamPractice.runPractice();
        // 3. Prácticas basadas en Java.dev (Collections, Set, List, Immutable)
        CollectionsPractice.runPractice();
        
        // 4. Prácticas Avanzadas de Collections
        AdvancedCollectionsPractice.runPractice();
    }
}
