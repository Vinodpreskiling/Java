package Com;

import java.util.Scanner;

public class Swap {
	public static void main(String[] args) {
	int a,b;
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the a value :");
	a=sc.nextInt();
	System.out.println("enter the b value:");
	b=sc.nextInt();
	System.out.println("Before Swapping :");
	System.out.println(" a =" +a );
	System.out.println(" b =" +b );
	int temp=a;
	a=b;
	b=temp;
	System.out.println("After Swapping :");
	System.out.println(" a =" +a );
	System.out.println(" b =" +b );
}
	
}
