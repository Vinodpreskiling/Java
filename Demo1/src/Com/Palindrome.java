package Com;
import  java.util.*;
public class Palindrome {

	public static void main(String[] args) {
		String s;
		System.out.println("enter the given String");
		Scanner sc=new Scanner(System.in);
		s=sc.nextLine();
		String s1="";
		for(int i=s.length()-1;i>=0;i--) {
			s1=s1+s.charAt(i);
		}
		System.out.println("Reverse string is :" + s1);
		if(s.equals(s1)) {
			System.out.println("Palidrome ");
		}
		else {
			System.out.println("Not Palidrome ");
		}

	}

}
