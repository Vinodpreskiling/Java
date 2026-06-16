package Set;
import java.util.*;
class Student {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

@Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Student)) return false;
        Student s = (Student) o;
        return id == s.id && name.equals(s.name);
    }


public int hashCode() {
        return Objects.hash(id, name);
    }


}
// Set : is used to store a collection of unique elements.
// Set does NOT allow duplicate values
// HashSet does not maintain insertion order
// Types of Set:
// 1. HashSet       - Fast, Unordered
// 2. TreeSet       - Sorted
// 3. LinkedHashSet - Insertion Order

public class HashSet1 {

    public static void main(String[] args) {

        // Creating HashSet
        HashSet<String> cars = new HashSet<String>();

        // Adding elements
        cars.add("BMw");
        cars.add("Volvo");
        cars.add("BMW");
        cars.add("Ford");
        cars.add("BMW");   // Duplicate - ignored
        cars.add("Mazda");

        // Printing HashSet (no duplicate, no order)
       // System.out.println(cars);

        // contains() : checks element exists or not
        //System.out.println(cars.contains("BMw"));

        // remove() : removes element
        cars.remove("Volvo");

        // size()
        //System.out.println("Size: " + cars.size());

        // for-each loop
        for (String s : cars) {
            //System.out.println(s);
        }

        // Iterator
        Iterator<String> it = cars.iterator();
        while (it.hasNext()) {
           // System.out.println(it.next());
        }
        HashSet<Student> emp=new HashSet<>();
        emp.add(new Student(20 , "vinod"));
        emp.add(new Student(21 , "vinod k"));
    
    for(Student s :emp) {
    	System.out.println("id :"+ s.id + "name " + s.name );
    }
}
}