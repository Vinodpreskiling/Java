package comA;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SortUsingStream {

    // Employee class inside same file
    static class Employee {
        int id;
        String name;
        double salary;

        Employee(int id, String name, double salary) {
            this.id = id;
            this.name = name;
            this.salary = salary;
        }

        @Override
        public String toString() {
            return id + " " + name + " " + salary;
        }
    }

    public static void main(String[] args) {

        ArrayList<Employee> empList = new ArrayList<>();

        empList.add(new Employee(101, "Vinod", 50000));
        empList.add(new Employee(102, "Amit", 65000));
        empList.add(new Employee(103, "Ravi", 45000));

        // Sort employees based on salary using Stream API
        List<Employee> sortedList =
                empList.stream()
                       .sorted(Comparator.comparingDouble(e -> e.salary))
                       .collect(Collectors.toList());

        // Print result
        sortedList.forEach(System.out::println);
    }
}