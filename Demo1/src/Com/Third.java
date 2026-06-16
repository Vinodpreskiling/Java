package Com;
import java.util.Scanner;
public class Third {

	public static void main(String[] args) {
		int a;
		Scanner sc=new Scanner(System.in);
		a=sc.nextInt();
		System.out.println("enter the a :");
		int b=sc.nextInt();
		System.out.println("enter the b :");
		if(a>b) {
			System.out.println("A IS MAXIMUM VALUE :" + a);
			System.out.println("A IS MINIMUM VALUE :" + b);
		}
		else {
			System.out.println("B IS MAXIMUM VALUE :" + b);
			System.out.println("A IS MINIMUM VALUE :" + a);
		}

	}

}
