package p1;
@FunctionalInterface
//for fuctional interface abstract methods should be one only
interface I{
	void add();
	//void sub();
}
@FunctionalInterface
interface j1{
	void sub();
}
interface j2{
	void mul();
	void div();
}
interface j3{
	void mul();
	void div();
}
interface k extends j1,j2{
	//k has 4 interface
	// marker interface :A marker interface in Java is an empty interface with no methods or fields
}
public class Demo2 {

}
