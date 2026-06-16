package comA;

import java.util.List;
import java.util.*;

class Employee {
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public double getSalary() {
        return salary;
    }
}
public class Second_highest {

	public static void main(String[] args) {
		List<Employee> emp=List.of(new Employee(1,"vinod" , 50000),new Employee(2 ,"ravi",40000)
				,new Employee(3,"kumar",30000));

Optional<Double> secondHighestSalary =emp.stream().map(Employee::getSalary).distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst();

secondHighestSalary.ifPresent(System.out::println);


	}

}
