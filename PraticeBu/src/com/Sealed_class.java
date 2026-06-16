package com;
//Sealed class
sealed class Vehicle permits Car, Bike {
    void display() {
        System.out.println("This is a vehicle");
    }
}

// Allowed subclass
final class Car extends Vehicle {
    void show() {
        System.out.println("Car class");
    }
}

// Allowed subclass
non-sealed class Bike extends Vehicle {
    void show() {
        System.out.println("Bike class");
    }
}

/*non-sealed class truck extends Vehicle{
	void show() {
		System.out.println("Bike class");
	}
}*/

// Main class
public class Sealed_class {
    public static void main(String[] args) {
        Car c = new Car();
        c.display();
        c.show();

        Bike b = new Bike();
        b.display();
        b.show();
    }
}
