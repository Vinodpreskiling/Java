package Set;
import java.util.*;

// Employee class
class Employee implements Comparable<Employee> {
    int id;
    String name;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Required for TreeSet (sorting logic)
    @Override
    public int compareTo(Employee e) {
        return this.id - e.id; // sort by id
    }
}

// Set : stores unique elements
// TreeSet : sorted order, no duplicates, no null

public class TreeSet1 {

    public static void main(String[] args) {

        // ===== TreeSet with String =====
        TreeSet<String> cars = new TreeSet<>();

        cars.add("Volvo");
        cars.add("BMW");
        cars.add("Ford");
        cars.add("BMW");   // duplicate - ignored
        cars.add("Mazda");

        // Printing TreeSet (sorted order)
        System.out.println(cars);

        // contains()
        System.out.println(cars.contains("BMW"));

        // remove()
        cars.remove("Ford");

        // for-each loop
        for (String s : cars) {
            System.out.println(s);
        }

        // Iterator
        Iterator<String> it = cars.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }

        // ===== TreeSet with Object =====
        TreeSet<Employee> employees = new TreeSet<>();

        employees.add(new Employee(20, "Vinod"));
        employees.add(new Employee(10, "Kumar"));
        employees.add(new Employee(30, "Ravi"));
        employees.add(new Employee(20, "Vinod")); // duplicate id → ignored

        for (Employee e : employees) {
            System.out.println("id: " + e.id + " name: " + e.name);
        }
    }
}