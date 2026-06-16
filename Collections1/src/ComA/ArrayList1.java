package ComA;
import java.util.*;
//ArrayList : like a resizable array 
//It is used to store ordered elements and allows duplicate values.
class Student {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

}
public class ArrayList1 {
	public static void main(String[] args) {
		 ArrayList<String> cars = new ArrayList<String>();
		    cars.add("Volvo");
		    cars.add("BMW");
		    cars.add("Ford");
		    cars.add("Mazda");
		   
		    //Add at index:Shifts existing elements to the right
		    cars.add(1, "vinod");
		   
		    //set at index : Replaces the element at the given index
		    cars.set(0, "vinod");
		    cars.remove(0);
		    cars.remove(String.valueOf("vinod"));
		    int size = cars.size();
		    System.out.println(cars);
		    for(String x : cars) {
		        System.out.println(x);
		    }
		    for(int i = 0; i < cars.size(); i++) {
		        System.out.println(cars.get(i));
		    }
		    Iterator<String> it = cars.iterator();
		    while(it.hasNext()) {
		        System.out.println(it.next());
		    }
		    //creating object
		    ArrayList<Student> students = new ArrayList<>();
		    students.add(new Student(1, "Vinod"));
		    students.add(new Student(2, "Kumar"));

		    for(Student s : students) {
		        System.out.println(s.id + " " + s.name);
		    }
	}

}
