package p1;
class Demo11{
	public int acc=10000;
	public int password=1234;
	
}
class Demo2 extends Demo11{
	void display() {
		System.out.println("acc_no " + acc);
		System.out.println("password :"+password);
	}
}
public class Single_inher {

	public static void main(String[] args) {
		Demo2 d1=new Demo2();
	    d1.display();
	}

}
