package comA;

import java.util.*;
import java.util.stream.Collectors;

class Employee1{
	int id;
	String name;
	String dept;
	int salary;
	Employee1(int id , String name , String dept , int salary){
		this.id=id;
		this.name=name;
		this.dept=dept;
		this.salary=salary;
	}
	public String getdept() {
		return dept;
	}
	public String getname() {
		return name;
	}
}
public class GroupByEm {

	public static void main(String[] args) {
		List<Employee1> emp=List.of(new Employee1(1,"vinod ","IT",40000),
				new Employee1(2, "Ravi", "HR", 40000),
			    new Employee1(3, "Anil", "IT", 60000),
			    new Employee1(4, "Kumar", "Finance", 55000),
			    new Employee1(5, "Suresh", "HR", 45000));

		Map<String, List<Employee1>> empByDept =
		        emp.stream()
		                 .collect(Collectors.groupingBy(Employee1::getdept));

		empByDept.forEach((dept, empList) -> {
		    System.out.println("Department: " + dept);
		    empList.forEach(e -> System.out.println("  " + e.getname()));
		});


	}

}
