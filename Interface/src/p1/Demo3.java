package p1;
interface sub{
	public abstract int sub(int a ,int b);
}
interface squr{
	public abstract int sq(int a);
}
interface Max{
	public abstract int ma(int a , int b);
}
interface Check{
	public abstract boolean iseven(int a);
}

public class Demo3 {
	public static void main(String[] args) {
		sub s=(a,b)->a-b;
		System.out.println(s.sub(200, 100));
		squr s1=a->a*a;
		System.out.println(s1.sq(10));
		Max s3=(a,b)->a>b ? a : b;
		System.out.println(s3.ma(200, 100));
		Check s4=a->a%2==0;
		System.out.println(s4.iseven(10));
		
		
	}

}
