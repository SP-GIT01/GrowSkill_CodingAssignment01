/*
25. WAP in Java 
		Create a class named school ,create name as their instance variables 
		Create a default constructor of this class which will have a print statement to display the name of school 
		Create a method inside the class which will display a message as "This School is based out of Kolkata"
		Create a object under main method and call the constructor and the method 
 */

package assignments;

class School {
    String schoolName = "ABCD";

    School() {
        System.out.println("School Name: " + schoolName);
    }

    void displayLocation() {
        System.out.println("This School is based out of Kolkata");
    }
}

public class SchoolSystem {
    public static void main(String[] args) {
        
        School obj = new School();
        obj.displayLocation();
        
        System.out.println("Concept: Using constructors for initialization and methods for behavior.");
        
    }
}