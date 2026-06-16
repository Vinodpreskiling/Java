package Com;
import java.util.Scanner;

public class Count_strings {
	public static void main(String[] args) {
		String s;
		System.out.println("enter the given string:");
		Scanner sc=new Scanner(System.in);
		s=sc.nextLine();
		int n=0;
		
		for(int i=0;i<s.length();i++)
		{
			n++;
		}
		System.out.println("number of charcter is :" + n);
		
	}

}
