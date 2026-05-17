/*
 16. Method Overriding with super
		Create a base class Hospital with a method emergencyService().
		Create a subclass CityHospital that overrides the method and calls parent method using super.emergencyService().
		Demonstrate overriding in main.
 */

package assignments;

class Hospital {
    void emergencyService() {
        System.out.println("Hospital: Parent Class method named  Emergency ");
    }
}

class CityHospital extends Hospital {
    void emergencyService() {
        super.emergencyService(); // Calling parent method
        System.out.println("\nIf super.emergencyService() was not called inside the child class, then Parent classed method wont get printed");
        System.out.println("CityHospital: Child Class method named Emergency to override.");
    }
}

public class superKeywordDemo {
    public static void main(String[] args) {
               
        CityHospital obj = new CityHospital();
        obj.emergencyService();
             
        System.out.println("\nConcept: The 'super' keyword is used to access parent class methods or constructors from within a subclass.");
    }
}