package comA;
class A extends Thread{
	public void run() {
		try {
	for(int i=1;i<10;i++) {
		System.out.println("I "+i);
		Thread.sleep(500);
	}
		}
		catch(Exception e) {
			
		}
}
}
class B extends Thread{
	public void run() {
		try {
	for(int j=1;j<10;j++) {
		System.out.println("         j "+j);
		Thread.sleep(1000);
	}
		}
		catch(Exception e) {
			
		}
}
}
public class Demo1 {

	public static void main(String[] args) {
		A a=new A();
		B b=new B();
		//a.abc();
		//b.xyz();
		a.start();
		b.start();
	}

}
