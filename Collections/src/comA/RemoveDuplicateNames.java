package comA;

import java.util.ArrayList;
import java.util.HashSet;

public class RemoveDuplicateNames {

    public static void main(String[] args) {

        // Create List with duplicate names
        ArrayList<String> names = new ArrayList<>();
        names.add("Vinod");
        names.add("Ravi");
        names.add("Anil");
        names.add("Ravi");
        names.add("Vinod");
        names.add("Suresh");

        // Remove duplicates using HashSet
        HashSet<String> uniqueNames = new HashSet<>(names);

        // Display result
        System.out.println("Names without duplicates:");
        for (String name : uniqueNames) {
            System.out.println(name);
        }
    }
}