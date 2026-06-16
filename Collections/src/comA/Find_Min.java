package comA;
import java.util.*;
public class Find_Min {
public static void main(String[] args) {
	  Scanner sc=new Scanner(System.in);
	  ArrayList<Integer> num=new ArrayList<>();
      for(int i=0;i<10;i++) {
      	System.out.println("enter " + i +" :");
      	num.add(sc.nextInt());
      }
     int min=num.get(0) ;
     for(int n : num) {
  	   if(n<min) {
  		   min=n;
  	   }
     }
     System.out.println("Minimum is :" +min);
	}

}
