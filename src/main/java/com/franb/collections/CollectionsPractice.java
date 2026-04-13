package com.franb.collections;

import java.util.*;

/**
 * Prácticas guiadas sobre el Java Collections Framework basadas en: - Listas,
 * Sets, Iteradores, e Inmutabilidad.
 */
public class CollectionsPractice {

    public static void runPractice() {
        System.out.println("\n--- PRÁCTICA DE COLLECTIONS FRAMEWORK ---");

        exercise1_ListVsSet();
        exercise2_IteratorsAndRemoval();
        exercise3_ImmutableCollections();
    }

    /**
     * Ejercicio 1: Diferencias entre List y Set. Objetivo: Ver cómo Set maneja
     * los duplicados y cómo podemos ordenar elementos.
     */
    private static void exercise1_ListVsSet() {
        System.out.println("\n[Ejercicio 1: List vs Set - Manejo de duplicados]");

        // 1. Empezamos con una lista que tiene elementos duplicados
        List<String> namesList = new ArrayList<>(Arrays.asList("Ana", "Pedro", "Juan", "Ana", "Maria", "Pedro"));
        System.out.println("Lista original (con duplicados): " + namesList);

        // TODO 1.1: Crea un HashSet a partir de namesList para eliminar los duplicados.
        Set<String> uniqueNames = new HashSet<>(namesList);
        System.out.println("HashSet (sin duplicados, desordenado): " + uniqueNames);

        // TODO 1.2: Crea un TreeSet a partir de namesList para eliminar duplicados Y ordenarlos alfabéticamente.
        Set<String> sortedUniqueNames = new TreeSet<>(namesList);
        System.out.println("TreeSet (sin duplicados, orden alfabético): " + sortedUniqueNames);
    }

    /**
     * Ejercicio 2: Iteradores y Modificación Concurrente. Objetivo: Entender
     * cómo eliminar elementos de una colección de forma segura mientras se está
     * iterando.
     */
    private static void exercise2_IteratorsAndRemoval() {
        System.out.println("\n[Ejercicio 2: Iterating y Removal]");

        List<Integer> numbers = new ArrayList<>(Arrays.asList(10, 15, 20, 25, 30, 35, 40));
        List<Integer> numbers2 = new ArrayList<>(Arrays.asList(10, 15, 20, 25, 30, 35, 40));
        System.out.println("Números iniciales: " + numbers);

        // CUIDADO: Forma INCORRECTA de eliminar elementos en un foreach
        // for (Integer n : numbers) {
        //     if (n % 2 != 0) numbers.remove(n); // Esto lanzará ConcurrentModificationException
        // }
        // TODO 2.1: Usa un Iterator explícito para recorrer la lista 'numbers' 
        // e invoca iterator.remove() para eliminar los números impares (n % 2 != 0).
        
        Iterator<Integer> it = numbers.iterator();
        while (it.hasNext()) {
            if (it.next() % 2 != 0) {
                it.remove();
            }
        }
        System.out.println("Números después de eliminar impares: " + numbers);
         
        // TODO 2.2: (Alternativa moderna) Haz lo mismo pero usando el método removeIf() 
        // de la interfaz Collection (introducido en Java 8). Para esto, crea una nueva 
        // lista o vacía/llena 'numbers' de nuevo para probarlo.
        numbers2.removeIf(n -> n % 2 != 0);
        System.out.println("Números después de eliminar impares: " + numbers2);
    }

    /**
     * Ejercicio 3: Colecciones Inmutables (Java 9+) Objetivo: Usar List.of() y
     * Set.of() y comprobar su inmutabilidad.
     */
    private static void exercise3_ImmutableCollections() {
        System.out.println("\n[Ejercicio 3: Immutable Collections]");

        // Creamos una lista inmutable
        List<String> unmodifiableList = List.of("Java", "C++", "Python");
        System.out.println("Lista inmutable: " + unmodifiableList);

        // TODO 3.1: Envuelve el siguiente código en un bloque try-catch 
        // que capture 'UnsupportedOperationException'.
        // Intenta añadir un elemento a 'unmodifiableList' y muestra un mensaje 
        // por consola cuando la excepción sea capturada.
        try {
            unmodifiableList.add("Rust");
        } catch (UnsupportedOperationException e) {
            System.out.println("Error: No se puede modificar la lista inmutable");
        }
    }
}
