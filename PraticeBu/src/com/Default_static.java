package com;
//A default method is a method with body inside interface.
//Static method in interface is called using interface name.
interface Demo {
    default void show() {
        System.out.println("Default method");
    }

    static void display() {
           System.out.println("Static method");
       }

}

class Test implements Demo {
    public static void main(String[] args) {
        Test t = new Test();
        t.show();
        Demo.display();
    }
}
