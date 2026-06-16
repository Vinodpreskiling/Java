package comA;
public class Demo {
public static void main(String[] args) {
	Integer a = 10; 
	System.out.println(a.getClass());
	int b = a;                      
	int c = Integer.parseInt("20");  
	System.out.println(c);
	Double d = 10.5;
	System.out.println(d.getClass());
	double x = d;
	double y = Double.parseDouble("25.75");
	System.out.println(y);
	Float f = 12.5f;
	float m = f;
	float n = Float.parseFloat("7.5");
	System.out.println(n);
	Long l = 10000L;
	long k = l;
	long h = Long.parseLong("5000");
	Boolean b1 = true;
	boolean b2 = b1;
	boolean b3 = Boolean.parseBoolean("true");
	Character c1 = 'A';
	char ch = c1;
	boolean isDigit = Character.isDigit('5');
	System.out.println(isDigit);



}
}
