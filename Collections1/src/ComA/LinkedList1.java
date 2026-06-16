package ComA;

import java.util.*;
class Employee {
    int id;
    String name;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

}

public class LinkedList1 {

    public static void main(String[] args) {

        // Creating LinkedList
        LinkedList<String> list = new LinkedList<>();

        // Adding elements
        list.add("Volvo");
        list.add("BMW");
        list.add("Ford");
        list.add("Mazda");

        // Add at beginning and end
        list.addFirst("First");
        list.addLast("Last");

        // Add at specific index
        list.add(2, "Vinod");

        // Update element
        list.set(1, "Updated");

        // Remove elements
        list.removeFirst();
        list.removeLast();
        list.remove(2);          // remove by index
        list.remove("Ford");     // remove by object

        // Display using for-each loop
        System.out.println("Using for-each loop:");
        for (String s : list) {
            System.out.println(s);
        }

        // Display using Iterator
        System.out.println("Using Iterator:");
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }

        // Access elements
        System.out.println("First element: " + list.getFirst());
        System.out.println("Last element: " + list.getLast());

        // Size of LinkedList
        System.out.println("Size: " + list.size());

LinkedList<Employee> students = new LinkedList<>();
        students.add(new Employee(1, "Vinod"));
        students.add(new Employee(2, "Kumar"));

        for (Employee s : students) {
            System.out.println(s.id + " " + s.name);

        
    }
}
}