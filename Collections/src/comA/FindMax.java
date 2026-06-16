package comA;
import java.util.*;
public class FindMax {
public static void main(String[] args) {
		ArrayList<Integer> num=new ArrayList<>();
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<10;i++) {
        	System.out.println("enter " + i +" :");
        	num.add(sc.nextInt());
        }
       int max=num.get(0) ;
       for(int n : num) {
    	   if(n>max) {
    		   max=n;
    	   }
       }
       System.out.println("Maximum number is :"+max);
	}
}


