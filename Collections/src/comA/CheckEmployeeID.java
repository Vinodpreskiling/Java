package comA;
import java.util.HashMap;

public class CheckEmployeeID {
    public static void main(String[] args) {
         HashMap<Integer, String> empMap = new HashMap<>();
        empMap.put(101, "Vinod");
        empMap.put(102, "Amit");
        empMap.put(103, "Ravi");
        int searchId = 102;
        if (empMap.containsKey(searchId)) {
            System.out.println("Employee ID " + searchId + " exists.");
        } else {
            System.out.println("Employee ID " + searchId + " does not exist.");
        }
    }
}