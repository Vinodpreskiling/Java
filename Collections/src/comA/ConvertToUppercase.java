package comA;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ConvertToUppercase {

    public static void main(String[] args) {

        List<String> names = new ArrayList<>();

        names.add("vinod");
        names.add("amit");
        names.add("ravi");
        names.add("suresh");

        // Convert list to uppercase using Stream API
        List<String> upperCaseList =
                names.stream()
                     .map(String::toUpperCase)
                     .collect(Collectors.toList());

        // Print result
        upperCaseList.forEach(System.out::println);
    }
}