package com;
import java.util.*;

class Emp {
    Scanner sc = new Scanner(System.in);
    int id=100;
    String name ="vinod", des="bank";
    int age=23, salary =40000;

    public Emp() {
        System.out.print("Enter the id: ");
        id = sc.nextInt();
        sc.nextLine(); 

        System.out.print("Enter the name: ");
        name = sc.nextLine();
        System.out.println("enter the age :");
    	int age =sc.nextInt();
    	System.out.println("enter the salary :");
    	int salary=sc.nextInt();
    	System.out.println("enter the designation :");
    	String des=sc.nextLine();
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age "+age);
        System.out.println("Designation :" + des);
        System.out.println("salary :" + salary);
        
    }
}

public class First {
    public static void main(String[] args) {
        Emp f = new Emp();
        f.display();
    }
}