package p1;

import java.util.Arrays;
import java.util.*;

public class Demo4 {
public static void main(String[] args) {
	List<Integer> list=Arrays.asList(10,20,30,40,50,70,70,90);
	//list.stream().forEach(System.out::println);
	//list.stream().distinct().forEach(System.out::println);
	//list.stream().sorted().forEach(System.out::println);
	//long count=list.stream().count();
	//System.out.println("Count :"+count);
	//long even=list.stream().filter(n->n%2==0).count();
	//System.out.println(even);
     System.out.println("=====================");
     //list.stream().sorted().distinct().skip(2).forEach(System.out::println);
     //list.stream().sorted().distinct().skip(2).limit(3).forEach(System.out::println);
     int first=list.stream().findFirst().get();
     System.out.println(first);
	}

}
