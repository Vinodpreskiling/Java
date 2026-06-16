package p1;
class Demo{
	public int acc=10000;
	public int password=1234;
	
}
class Demo1 extends Demo{
	void display() {
		System.out.println("acc_no " + acc);
		System.out.println("password :"+password);
	}
}

public class Inheritance {

	public static void main(String[] args) {
		
    Demo1 d1=new Demo1();
    d1.display();
	}

}
