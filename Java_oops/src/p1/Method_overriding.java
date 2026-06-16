package p1;
class Module1{
	void print() {
		System.out.println("It is a parent class :");
	}
}
class Module2 extends Module1{
	void print() {
		System.out.println("It is a Subclass1: :");
		System.out.println("SI.NO :" + 1);
	}
}
class Module3 extends Module1{
	@Override 
	void print() {
		System.out.println("It is a Subclass2: :");
		System.out.println("SI.NO :" + 2);
	}
}
class Module4 extends Module1{
	void print() {
		System.out.println("It is a Subclass3: :");
		System.out.println("SI.NO :" + 3);
	}
}
public class Method_overriding {
public static void main(String[] args) {
		Module1 m1=new Module1();
		Module2 m2=new Module2();
		Module3 m3=new Module3();
		Module4 m4=new Module4();
         m1=m2;
         m1.print();
         m1=m3;
         m1.print();
         m1=m4;
         m1.print();
	}

}
