package comA;
import java.util.*;
import java.util.stream.Collectors;

class Employee2{
	int id;
	String name;
	String dept;
	int salary;
	Employee2(int id , String name , String dept , int salary){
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
public class Count_emp {

	public static void main(String[] args) {
		List<Employee2> emp=List.of(new Employee2(1,"vinod ","IT",40000),
				new Employee2(2, "Ravi", "HR", 40000),
			    new Employee2(3, "Anil", "IT", 60000),
			    new Employee2(4, "Kumar", "Finance", 55000),
			    new Employee2(5, "Suresh", "HR", 45000));
		Map<String, Long> deptCount =
		        emp.stream()
		                 .collect(Collectors.groupingBy(
		                     Employee2::getdept,
		                     Collectors.counting()
		                 ));
		deptCount.forEach((dept, count) ->
        System.out.println(dept + " : " + count)
);
	
	}

}
