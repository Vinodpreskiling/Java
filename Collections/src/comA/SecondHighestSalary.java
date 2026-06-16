package comA;

import java.util.*;
import java.util.stream.Collectors;

public class SecondHighestSalary {

    // Employee class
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

        List<Employee> empList = new ArrayList<>();

        empList.add(new Employee(101, "Vinod", 50000));
        empList.add(new Employee(102, "Amit", 65000));
        empList.add(new Employee(103, "Ravi", 45000));
        empList.add(new Employee(104, "Suresh", 60000));

        // Find second highest salary employee
        Employee secondHighest =
                empList.stream()
                       .sorted(Comparator.comparingDouble((Employee e) -> e.salary)
                                         .reversed())
                       .skip(1)
                       .findFirst()
                       .orElse(null);

        System.out.println("Second Highest Salary Employee:");
        System.out.println(secondHighest);
    }
}