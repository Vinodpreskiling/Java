package com;
@FunctionalInterface
//for fuctional interface abstract methods should be one only
//A functional interface is an interface that has only one abstract method.
interface I{
	void add();
	//void sub();
}
@FunctionalInterface
interface j1{
	void sub();
	default void show() {
		System.out.println("default method:");
	}
}
interface j2{
	void mul();
	void div();
}
interface j3{
	void mul();
	void div();
}
/*From j1 → 1 abstract method (sub)
From j2 → 2 abstract methods (mul, div)

👉 Total = 3 abstract methods
So it cannot be functional interface
*/
//@FunctionalInterface
interface k extends j1,j2{
	//k has 4 interface
	// marker interface :A marker interface in Java is an empty interface with no methods or fields
}
public class Functional {
    
}
