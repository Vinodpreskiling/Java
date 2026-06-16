package comA;
import java.util.*;
public class Sorted_usingStream {
public static void main(String[] args) {
		ArrayList<String> names=new ArrayList<>();
		names.add("vinod");
		names.add("viswa");
		names.add("ravi");
		names.add("ram");
		names.add("kumar");
		List<String> sorted=names.stream().sorted().toList();
		System.out.println("Alphabatical order is :");
		/*for(String name : sorted) {
			System.out.println(name);
		
		}*/
		sorted.forEach(System.out::println);
		}

}
