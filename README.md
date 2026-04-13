# Mini Java Collections

Un proyecto de práctica enfocado en asentar conceptos del Core Avanzado de Java.

## Contenido de las Prácticas

Este repositorio contiene varios fragmentos de código orientados al estudio de:

1. **Generics & Internals**: Una implementación simplificada de `MyArrayList` para entender el *Type Erasure*, el uso de arrays internos de `Object` y la implementación manual de un `Iterator` (`Iterable`).
2. **Java Collections Framework**: Ejercicios prácticos comparando `List` y `Set`, eliminando elementos de forma segura usando `Iterator` y `removeIf`, y el uso de **Colecciones Inmutables** (introducidas en Java 9).
3. **Streams API**: Uso de pipelines complejos con `filter`, `map`, `reduce`, y el colector `groupingBy`.

## Cómo ejecutar

El proyecto está configurado con **Maven**. Puedes compilar y ejecutar el proyecto desde la terminal usando el siguiente comando:

```bash
mvn clean compile exec:java
```

*(La clase principal `com.franb.Main` ya está configurada en el `pom.xml` dentro del plugin `exec-maven-plugin`)*.
