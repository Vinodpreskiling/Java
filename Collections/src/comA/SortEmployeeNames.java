package comA;
import java.util.ArrayList;
import java.util.Collections;
public class SortEmployeeNames {
public static void main(String[] args) {
        ArrayList<String> employees = new ArrayList<>();

        employees.add("Vinod");
        employees.add("Ravi");
        employees.add("Anil");
        employees.add("Suresh");
        employees.add("Kumar");

        // Sort employee names alphabetically
        Collections.sort(employees);

        // Display sorted names
        System.out.println("Employee Names in Alphabetical Order:");
        for (String name : employees) {
            System.out.println(name);
        }
    }
}