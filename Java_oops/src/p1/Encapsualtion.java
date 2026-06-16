package p1;
import java.util.Scanner;
class Name{
	private int age;
	private int empid;
	private String name;
	void setname(String n) {
		name=n;
	}
	String getname() {
		return name;
		
	}
	void setage(int a) {
		age=a;
	}
	int getage() {
		return age;
		
	}
	void setempid(int e) {
		empid=e;
	}
	int getempid(){
		return empid;
		
	}
	
}

public class Encapsualtion {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the name:");
		String s=sc.nextLine();
		Name n=new Name();
		n.setname(s);
		System.out.println("enter the empid:");
		int e=sc.nextInt();
		n.setempid(e);
		System.out.println("enter the salary :");
		int s1=sc.nextInt();
		n.setage(s1);
		System.out.println(n.getname());
		System.out.println(n.getempid());
		System.out.println(n.getage());
		sc.close();
		
	}

}
