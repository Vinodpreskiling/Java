package comA;

import java.util.ArrayList;
import java.util.List;

class Employee {
    int id;
    String name;
    int salary;

    Employee(int id, String name, int salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
}

public class Employee50000 {
    public static void main(String[] args) {

        List<Employee> employees = new ArrayList<>();

        employees.add(new Employee(1, "Vinod", 60000));
        employees.add(new Employee(2, "Kumar", 45000));
        employees.add(new Employee(3, "Ravi", 75000));
        employees.add(new Employee(4, "Anil", 30000));

        // Filter employees whose salary > 50000
        employees.stream()
                 .filter(e -> e.salary > 50000)
                 .forEach(e ->
                     System.out.println(e.id + " " + e.name + " " + e.salary)
                 );
    }
}

