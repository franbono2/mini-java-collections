package com.franb.collections;

import java.time.LocalDate;
import java.util.*;

/**
 * Prácticas de nivel intermedio/experto sobre el Java Collections Framework.
 * Basadas en: Maps, Lambdas, SortedMaps, Queues/Deques, Custom Keys y ArrayList vs LinkedList.
 */
public class AdvancedCollectionsPractice {

    public static void runPractice() {
        System.out.println("\n--- PRÁCTICA AVANZADA DE COLLECTIONS ---");
        exercise1_MapsAndLambdas();
        exercise2_SortedMaps();
        exercise3_DequesAndStacks();
        exercise4_CustomMapKeys();
        exercise5_ArrayListVsLinkedList();
    }

    /**
     * Ejercicio 1: Maps y Lambdas (computeIfAbsent, merge).
     * Objetivo: Contar la frecuencia de palabras y agrupar elementos eficientemente.
     */
    private static void exercise1_MapsAndLambdas() {
        System.out.println("\n[Ejercicio 1: Maps y Lambdas]");
        List<String> words = Arrays.asList("java", "python", "java", "c++", "java", "python", "go");

        Map<String, Integer> wordCount = new HashMap<>();

        // TODO 1.1: Usa el método 'merge' de Map para contar la frecuencia de cada palabra en la lista 'words'.
        // Iteramos sobre la lista y por cada palabra actualizamos su valor en wordCount. 
        for (String word : words) {
            wordCount.merge(word, 1, Integer::sum);
        }

        System.out.println("Frecuencia de palabras: " + wordCount);

        Map<Integer, List<String>> wordsByLength = new HashMap<>();

        // TODO 1.2: Usa el método 'computeIfAbsent' para agrupar las palabras ÚNICAS por su longitud en 'wordsByLength'.
        Set<String> uniqueWords = new HashSet<>(words);
        for (String word : uniqueWords) {
            wordsByLength.computeIfAbsent(word.length(), k -> new ArrayList<>()).add(word);
        }

        System.out.println("Palabras agrupadas por longitud: " + wordsByLength);
    }

    /**
     * Ejercicio 2: Sorted Maps (TreeMap).
     * Objetivo: Realizar consultas de rangos sobre claves ordenadas.
     */
    private static void exercise2_SortedMaps() {
        System.out.println("\n[Ejercicio 2: Sorted Maps]");

        // Un calendario de eventos usando fechas como claves. Al estar en un TreeMap, estarán ordenadas cronológicamente.
        NavigableMap<LocalDate, String> events = new TreeMap<>();
        events.put(LocalDate.of(2026, 4, 15), "Reunión de equipo");
        events.put(LocalDate.of(2026, 4, 10), "Lanzamiento de producto");
        events.put(LocalDate.of(2026, 4, 20), "Conferencia de desarrolladores");
        events.put(LocalDate.of(2026, 4, 18), "Entrevista técnica");
        events.put(LocalDate.of(2026, 4, 12), "Revisión de código");

        System.out.println("Todos los eventos (Ordenados automáticamente): " + events);

        // TODO 2.1: Obtén un sub-mapa con aquellos eventos que ocurran entre el 12 de Abril del 2026 (inclusivo) 
        // y el 18 de Abril del 2026 (inclusivo).
        LocalDate startDate = LocalDate.of(2026, 4, 12);
        LocalDate endDate = LocalDate.of(2026, 4, 18);
        SortedMap<LocalDate, String> subEvents = events.subMap(startDate, true, endDate, true);

        System.out.println("Eventos entre el 12 y 18 de Abril: " + subEvents);

        // TODO 2.2: Encuentra y muestra el último evento que haya ocurrido estrictamente ANTES del 15 de Abril de 2026.
        Map.Entry<LocalDate, String> previousEvent = events.lowerEntry(LocalDate.of(2026, 4, 15));

        System.out.println("Último evento antes del 15 de Abril: " + (previousEvent != null ? previousEvent.getValue() : "Ninguno"));
    }

    /**
     * Ejercicio 3: Deque (Double Ended Queue).
     * Objetivo: Usar Deque como una "Pila" (Stack) para verificar paréntesis balanceados.
     */
    private static void exercise3_DequesAndStacks() {
        System.out.println("\n[Ejercicio 3: Deque para paréntesis balanceados]");
        String expression = "{[()]}";

        // TODO 3.1: Completa la lógica para verificar si los paréntesis de 'expression' están balanceados.
        // En Java moderno, ArrayDeque es la clase recomendada superior a 'Stack' para crear una pila LIFO.
        Deque<Character> stack = new ArrayDeque<>();
        boolean isBalanced = true;

        for (char ch : expression.toCharArray()) {
            if (ch == '{' || ch == '[' || ch == '(') {
                stack.push(ch);
            } else if (ch == '}' || ch == ']' || ch == ')') {
                if (stack.isEmpty()) {
                    isBalanced = false;
                    break;
                }
                char top = stack.pop();
                if ((ch == '}' && top != '{') || (ch == ']' && top != '[') || (ch == ')' && top != '(')) {
                    isBalanced = false;
                    break;
                }
            }
        }

        if (!stack.isEmpty()) {
            isBalanced = false;
        }

        System.out.println("La expresión " + expression + " está balanceada? " + isBalanced);
    }

    /**
     * Ejercicio 4: Eligiendo Claves para Maps (Custom Keys).
     * Objetivo: Entender la importancia de equals() y hashCode().
     */
    private static void exercise4_CustomMapKeys() {
        System.out.println("\n[Ejercicio 4: Custom Keys en Maps]");

        class PersonKey {
            String id;
            String country;

            PersonKey(String id, String country) {
                this.id = id;
                this.country = country;
            }

            // TODO 4.1: Sobrescribe equals() y hashCode() adecuadamente. 
            
            @Override
            public boolean equals(Object o) {
                if (this == o) {
                    return true;
                }
                if (o == null || getClass() != o.getClass()){
                    return false;
                }
                PersonKey personKey = (PersonKey) o;
                return id.equals(personKey.id) && country.equals(personKey.country);
            }

            @Override
            public int hashCode() {
                return Objects.hash(id, country);
            }
        }

        Map<PersonKey, String> personDetails = new HashMap<>();
        PersonKey key1 = new PersonKey("123", "ES");
        PersonKey keyEquivalentTo1 = new PersonKey("123", "ES"); // Mismos datos, pero otra referencia en memoria.

        personDetails.put(key1, "Detalles de Persona 123 (ES)");

        String value = personDetails.get(keyEquivalentTo1);
        System.out.println("Valor recuperado con una instancia diferente que tiene los mismos datos: " + value);
    }

    /**
     * Ejercicio 5: ArrayList vs LinkedList
     * Objetivo: Entender en qué caso ArrayList es más eficiente que LinkedList y viceversa.
     */
    private static void exercise5_ArrayListVsLinkedList() {
         System.out.println("\n[Ejercicio 5: ArrayList vs LinkedList]");

         // TODO 5.1: Cuestión teórica.
         // ¿Cual de las dos implementaciones (ArrayList o LinkedList) elegirías en los siguientes casos?
         // 1) Leer elementos frecuentemente de manera alteatoria (Random Access) usando list.get(index)?
         // 2) Modificar frecuentemente (eliminar/insertar) en las posiciones iniciales o centrales utilizando iteradores?
         // Modifica los printlns para escribir tu respuesta.
         System.out.println("Respuesta caso 1: ArrayList"); 
         System.out.println("Respuesta caso 2: LinkedList");

         // TODO 5.2: Usa un 'ListIterator' en esta LinkedList para recorrerla hacia el inicio (de la cola a la cabeza).
         List<String> names = new LinkedList<>(Arrays.asList("Alice", "Bob", "Charlie", "Diana"));
         System.out.println("Nombres usando ListIterator en orden inverso:");
         ListIterator<String> iterator = names.listIterator(names.size());
         while (iterator.hasPrevious()) {
             System.out.println(iterator.previous());
         }
    }
}
