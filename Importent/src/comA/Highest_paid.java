package comA;

import java.util.*;
import java.util.stream.Collectors;

// -------- EMPLOYEE CLASS --------
class Empid23 {
    int id;
    String name;
    String department;
    double salary;

    Empid23(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    public String getName() {
        return name;
    }
}

// -------- MAIN CLASS --------
public class Highest_paid {

    public static void main(String[] args) {

        // Employee list
        List<Empid23> employees = Arrays.asList(
            new Empid23(1, "Vinod", "IT", 50000),
            new Empid23(2, "Ravi", "HR", 45000),
            new Empid23(3, "Anil", "IT", 70000),
            new Empid23(4, "Kumar", "Finance", 65000),
            new Empid23(5, "Suresh", "HR", 55000)
        );

        // Find highest paid employee in each department
        Map<String, Optional<Empid23>> highestPaidByDept =
                employees.stream()
                         .collect(Collectors.groupingBy(
                        		 Empid23::getDepartment,
                             Collectors.maxBy(
                                 Comparator.comparingDouble(Empid23::getSalary)
                             )
                         ));

        // Display result
        System.out.println("=== Highest Paid Employee by Department ===");

        highestPaidByDept.forEach((dept, empOpt) -> {
            empOpt.ifPresent(emp ->
                System.out.println(
                    "Department: " + dept +
                    ", Name: " + emp.getName() +
                    ", Salary: " + emp.getSalary()
                )
            );
        });
    }
}