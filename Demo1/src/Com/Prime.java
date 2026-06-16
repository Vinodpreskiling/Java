package Com;
import java.util.Scanner;
public class Prime {

	public static void main(String[] args) {
		int n;
		System.out.println("enter the given number :");
		Scanner sc=new Scanner(System.in);
		n=sc.nextInt();
		boolean isprime =true;
		for(int i=2;i<n;i++) {
			if(n%i==0) {
				isprime = false;
				break;
			}
		}
		if(isprime) {
			System.out.println("given number is prime ");
		}
		else {
			System.out.println("given number is not  prime ");
		}

	}

}
