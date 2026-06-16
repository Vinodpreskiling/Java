package Com;

import java.util.Scanner;

public class Fibanocie {
	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the first element :");
	int i=sc.nextInt();
	System.out.println("enter the second element :");
    int j=sc.nextInt();
	System.out.println("how many no.of.print:");
	int n=sc.nextInt();
	System.out.print(i +" ");
	System.out.print(j +" ");
	for(int k=0;k<n-2;k++) {
		int sum=i+j;
		System.out.print(sum+" ");
		i=j;
		j=sum;
	}

}
}
