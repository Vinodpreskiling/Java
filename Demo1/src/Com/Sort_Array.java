package Com;
import java.util.Scanner;
public class Sort_Array {
	public static void main(String[] args) {
		int n;
		System.out.println("enter no.of.elements in array :");
		Scanner sc=new Scanner(System.in);
		n=sc.nextInt();
		int a[]=new int[n];
for(int i=0;i<n;i++) {
			a[i]=sc.nextInt();
		}
  System.out.println("Before sorting array :");
  for(int i=0;i<n;i++) {
	  System.out.print(a[i]+ " ");
  }
  System.out.println();
		
	
	for(int i=0;i<n;i++) {
		for(int j=i;j<n;j++) {
			if(a[i]>a[j]) {
				int temp=a[i];
				a[i]=a[j];
				a[j]=temp;
				
			}
		}
	}
	System.out.println("after sorting  :");
	for(int i=0;i<n;i++) {
		System.out.print(a[i]+ " ");
	}

}
}
