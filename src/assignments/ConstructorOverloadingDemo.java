/*
26. WAP in Java to create a class named school 
		create name, address,strength as their instance variables 
		Create two constructor one with two variables and one with all the three variables 
		Create a method that will display all the three parameters 
		create two object of this class and call the respective methods 
 */

package assignments;

class Schools {
    String name;
    String address;
    int strength;

    // Constructor with two variables
    Schools(String n, String a) {
        this.name = n;
        this.address = a;
    }

    // Constructor with three variables
    Schools(String n, String a, int s) {
        this.name = n;
        this.address = a;
        this.strength = s;
    }

    void displayData() {
        System.out.println("Name: " + name + ", Address: " + address + ", Strength: " + strength);
    }
}

public class ConstructorOverloadingDemo {
    public static void main(String[] args) {
        
        Schools obj = new Schools("School ABCD", "Address of School ABCD");
        Schools obj1 = new Schools("School PQRS", "Address of School PQRS", 2000);
        
        obj.displayData();
        obj1.displayData();
        
        System.out.println("Concept: Constructor Overloading allows a class to have multiple constructors with different parameter lists.");
        
    }
}