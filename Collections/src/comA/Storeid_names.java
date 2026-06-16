package comA;
import java.util.*;
public class Storeid_names {
public static void main(String[] args) {
		HashMap<Integer , String> emp=new HashMap<>();
		emp.put(1, "vinod");
		emp.put(2, "kumar");
		emp.put(3, "ravi");
		emp.put(4, "ram");
		emp.put(5, "viswa");
		for(Map.Entry<Integer , String> empid: emp.entrySet()) {
			System.out.println("Emp id :"+empid.getKey() +" "+ "name :" + empid.getValue());
		}

	}

}
