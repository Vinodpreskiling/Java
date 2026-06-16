package comA;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class FindNamesStartingWithA {

    public static void main(String[] args) {

        List<String> names = new ArrayList<>();

        names.add("Amit");
        names.add("Vinod");
        names.add("Anil");
        names.add("Ravi");
        names.add("Ajay");

        // Find names starting with 'A' using Stream API
        List<String> result =
                names.stream()
                     .filter(name -> name.startsWith("A")).toList();
                 

        // Print result
        result.forEach(System.out::println);
    }
}