package p1;
abstract class Demo01{
	void land() {
		System.out.println("Flight is landing:");
	}
	abstract void takeoff(); 
	//method abstract means class must be abstract 
	//for abstract method body doesn't exist
}
class cargo extends Demo01{
	//abstract methods must be overridden in child class
	void takeoff() {
		System.out.println("Flight is takingoff");
	}
}

public class Abstraction {

	public static void main(String[] args) {
		//we can't create object for abstraction class
		//so we use inheritance then create object
		cargo d1=new cargo();
		d1.land();
		d1.takeoff();
	}

}
