package Com;
import java.util.Scanner;
public class RemoveRepeted {

	public static void main(String[] args) {
		String s;
		System.out.println("enter the given string :");
			Scanner sc=new Scanner(System.in);
			s=sc.nextLine();
			for(int i=0;i<s.length();i++) {
				boolean repeted=true;
				for(int j=0;j<=i;j++) {
					if(s.charAt(i)==s.charAt(j) && i!=j) {
						repeted=false;
						break;
					}
					
				}
				if(repeted) {
					System.out.print(s.charAt(i));
				}
				
			}
			
	}

}
