package Com;
import java.util.Scanner;
public class Count_digits {

	public static void main(String[] args) {
		int d=0 , n;
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number :");
		n=sc.nextInt();
		while(n!=0) {
			int rem=n%10;
			d++;
			n=n/10;
		}
		System.out.println("total digits is :" + d);
	}

}
