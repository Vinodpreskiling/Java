package p1;
class Demo12{
	public int acc_no=12;
	public String name="vinod";
}
class Demo13 extends Demo12{
	public int empid=1233;
}
class Demo14 extends Demo13{
	void dis() {
		System.out.println("Acc_no is :"+ acc_no);
		System.out.println("name is :"+ name);
		System.out.println("Emp Id :"+ empid);
	}
}
public class MultiLevel {

	public static void main(String[] args) {
		Demo14 d1=new Demo14();
		d1.dis();
	}

}
