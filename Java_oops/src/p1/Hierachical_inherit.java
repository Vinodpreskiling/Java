package p1;
import java.util.*;
class Demo0{
	public int acc_no=12345;
	public int age=20;
	public String name="vinod";
	public double empid=1111;
}
class Demo3 extends Demo0{
	void display( ) {
		System.out.println("Acc_no is :" + acc_no);
		System.out.println("Age is :" +age);
	}
}
class 	Demo4 extends Demo0{
	void display() {
		System.out.println("Emp ID" +empid);
		System.out.println("NAME IS :" +name);
	}
}

	
public class Hierachical_inherit {

	public static void main(String[] args) {
		/*Scanner sc=new Scanner(System.in);
        System.out.println("enter the name:");
        String name=sc.nextLine();
        System.out.println("enter the empid :");
        double empid=sc.nextDouble();
        System.out.println("enter the acc_id :");
        int acc_no=sc.nextInt();
        System.out.println("enter the age :");
        int age=sc.nextInt();*/
        Demo3 d1=new Demo3();
        Demo4 d2 = new Demo4();
        d1.display();
        d2.display();
	}

}

