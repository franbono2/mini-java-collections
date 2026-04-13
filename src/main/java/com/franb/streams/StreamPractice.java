package com.franb.streams;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Práctica 2: Usar streams en pipelines complejos.
 */
public class StreamPractice {

    // Usaremos un Record (disponible desde Java 14+) para modelar nuestros datos de forma concisa.
    // Es equivalente a una clase inmutable con constructor, getters, equals, hashCode y toString.
    public record Employee(String name, String department, double salary) {}

    public static void runPractice() {
        List<Employee> employees = List.of(
            new Employee("Alice", "Engineering", 85000),
            new Employee("Bob", "Sales", 60000),
            new Employee("Charlie", "Engineering", 95000),
            new Employee("Diana", "HR", 55000),
            new Employee("Evan", "Sales", 70000),
            new Employee("Fiona", "Engineering", 110000)
        );

        System.out.println("--- PRÁCTICA DE STREAMS ---");

        // Ejercicio 1: Filtrar empleados de "Engineering" con sueldo mayor a 90k
        // y mapearlos a una lista de solo sus nombres en mayúsculas.
        List<String> topEngineers = employees.stream()
                .filter(e -> e.department().equals("Engineering"))
                .filter(e -> e.salary() > 90000)
                .map(Employee::name)
                .map(String::toUpperCase)
                .toList(); // desde Java 16 podemos usar toList() directamente en vez de collect()
        
        System.out.println("Top Engineers (Filter, Map, toList): " + topEngineers);

        // Ejercicio 2: Agrupar empleados por departamento y calcular el salario promedio
        Map<String, Double> averageSalaryByDept = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::department,
                        Collectors.averagingDouble(Employee::salary)
                ));

        System.out.println("Salario promedio por dev (GroupingBy, AveragingCollector): " + averageSalaryByDept);

        // Ejercicio 3: Encontrar el empleado que más cobra usando max() y Comparator
        employees.stream()
                 .max((e1, e2) -> Double.compare(e1.salary(), e2.salary()))
                 .ifPresent(e -> System.out.println("Empleado con mayor salario (Max, Optional): " + e.name()));
                 
        // TODO: Ejercicio para ti - Calcula la suma total de todos los salarios usando el método .reduce()
        // double totalSalary = employees.stream()...
    }
}
