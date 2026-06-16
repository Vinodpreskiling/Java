//shadowing  : when local variables and instant variables matches its 
//occur it's resolve by using this method :
package p1;

import java.util.Scanner;

class Name1{
	private int age;
	private int empid;
	private String name;
	void setname(String name) {
		this.name=name;
	}
	String getname() {
		return name;
		
	}
	void setage(int age) {
		this.age=age;
	}
	int getage() {
		return age;
		
	}
	void setempid(int empid) {
		this.empid=empid;
	}
	int getempid(){
		return empid;
		
	}
}

public class Shallowing {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the name:");
		String s=sc.nextLine();
		Name1 n=new Name1();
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
