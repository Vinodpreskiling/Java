package p1;
interface Bank{
	void withdraw();
	void deposit();
	//default static methods no need to override
	default void ot() {
		// we must proivde body	
	}
	static void Atm(){
		// we must proivde body
	}
}
class Sbi implements Bank{
	public void withdraw() {
		
	}
	public void deposit() {
		
	}
	
}
public class Demo1 {

}
