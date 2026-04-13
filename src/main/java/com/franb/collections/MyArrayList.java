package com.franb.collections;

import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Práctica 1: Implementar una colección propia usando Generics.
 *
 * Esta clase es una implementación súper simplificada inspirada en ArrayList.
 * Su objetivo es ayudarte a entender cómo funcionan los Generics por debajo
 * (type erasure, por qué usamos Object[] en lugar de T[]), y cómo funciona el
 * patrón Iterator que permite usar el bucle for-each.
 */
public class MyArrayList<T> implements Iterable<T> {

    // Los elementos se guardan internamente como Objects debido al Type Erasure
    private Object[] elements;
    private int size;
    private static final int DEFAULT_CAPACITY = 10;

    public MyArrayList() {
        this.elements = new Object[DEFAULT_CAPACITY];
        this.size = 0;
    }

    public void add(T element) {
        if (size == elements.length) {
            grow();
        }
        elements[size++] = element;
    }

    public T get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        // Casteamos el Object al tipo genérico T al salir de la colección
        return (T) elements[index];
    }

    public int size() {
        return size;
    }

    /**
     * Dobla la capacidad del array interno cuando se llena
     */
    private void grow() {
        int newCapacity = elements.length * 2;
        elements = Arrays.copyOf(elements, newCapacity);
    }

    /**
     * Implementar Iterable nos obliga a proveer un Iterator. Esto es el "magia"
     * que permite que hagamos: for(T item : miLista)
     */
    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private int currentIndex = 0;

            @Override
            public boolean hasNext() {
                return currentIndex < size;
            }

            @Override
            public T next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                return (T) elements[currentIndex++];
            }
        };
    }
}
