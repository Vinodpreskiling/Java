package Com;
import java.util.Scanner;

public class Even_number {

	public static void main(String[] args) {
		int n;
		System.out.println("enter the given number:");
		Scanner sc=new Scanner(System.in);
		n=sc.nextInt();
		if(n%2==0) {
			System.out.println(n +" is a even number:");
		}
		else {
			System.out.println(n +" is odd number:");
		}

	}

}
