package p1;
import java.util.*;
public class Demo5 {
public static void main(String[] args) {
   List<Integer> list=Arrays.asList(10,20,10,45,21);
   //List<Integer> evenlist= list.stream().filter(n->n%2==0).toList();
   //filter : it is used select elements based on condition
   //System.out.println(evenlist);
   //List<String> list1=Arrays.asList("ram" , "vinod" ,"ravi");
   //map is used convert the type
   //List<String> upper=list1.stream().map(String::toUpperCase).toList();
   //System.out.println(upper);
   //sorted
   //list.stream().sorted().forEach(System.out::println);
   //distinct 
   //list.stream().distinct().forEach(System.out::println);
   //Limit
   //list.stream().limit(3).distinct().forEach(System.out::println);
   //skip
   // list.stream().skip(2).distinct().forEach(System.out::println);
   //peek

//List<Integer> result =list.stream().distinct().peek(n -> System.out.println("Processing: " + n))
                    //.toList();

        //System.out.println("Final List: " + result);
        //FOR EACH
       //list.stream().forEach(System.out::println);
//collect 
       //long count=list.stream().count();
       //System.out.println(count);
     
       //int max = list.stream().max(Comparator.naturalOrder()).orElse(0);
         //System.out.println(max);
   //int min=list.stream().min(Comparator.naturalOrder()).orElse(0);
   //System.out.println(min);
   int sum=list.stream().reduce(0, (a,b)->a+b);
   System.out.println(sum);
   int sub=list.stream().reduce(0, (a,b)->a-b);
   System.out.println(sub);

   
   
}

}
