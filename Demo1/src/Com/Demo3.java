package Com;
import java.util.*;
class Programs{
	Scanner sc=new Scanner("System.in");
	int a=20,b=25;
	void add() {
		System.out.println("SM IS : " + (a+b));
	}
	void max() {
		if(a>b) {
			System.out.println("a is max number:");
		}
		else {
			System.out.println("b is max number:");
		}
	}
	void min() {
		if(a<b) {
			System.out.println("a is min number:");
		}
		else {
			System.out.println("b is min number:");
		}	}
	void avg() {
		System.out.println("Avg is :"+ a+b/2);
	}
	
}

public class Demo3 {

	public static void main(String[] args) {
	int ch1=0;
	
	
	do {
		System.out.println("enter 1 is  : add");
		System.out.println("enter 2 is : Maximum number");
		System.out.println("3 of 2 number:");
		System.out.println("enter 4averge of 2 numbers :");
		System.out.println("enter 5: exit");
		Scanner sc=new Scanner(System.in);
		Programs p=new Programs();
		ch1=sc.nextInt();
		
		if(ch1==1) {
			p.add();
		}
		if(ch1==2) {
			p.max();
		}
		if(ch1==3) {
			p.min();
		}
		if(ch1==4) {
			p.avg();
		}
	}while(ch1!=5);
		
	

	}

}
