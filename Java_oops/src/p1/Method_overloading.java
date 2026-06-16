package p1;
class Demo02{
	int add(int a , int b) {
		return a+b;
	}
	int add(int a , int b , int c) {
		return a+b+c;
	}
	double add(double a , double b) {
		return a+b;
	}
}

public class Method_overloading {

	public static void main(String[] args) {
		Demo02 d1 = new Demo02();
		System.out.println(d1.add(20, 32));
		System.out.println(d1.add(21, 23,24));
		System.out.println(d1.add(21.5, 22.5));

	}

}
