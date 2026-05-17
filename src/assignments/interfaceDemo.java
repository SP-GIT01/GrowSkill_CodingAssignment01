/*
 18. Interface with Multiple Implementations
		Create an interface Transport with method booking().
		Implement it in Bus and Flight classes.
		Call using interface reference.
 */

package assignments;

interface Transport {
    void booking();
}

class Bus implements Transport {
    public void booking() { 
    	System.out.println("Bus ticket booked for Road travel."); 
    }
}

class Flight implements Transport {
    public void booking() { 
    	System.out.println("Flight ticket booked for Air travel."); 
    }
}

public class interfaceDemo {
    public static void main(String[] args) {

    	Transport obj;
        obj = new Bus();
        obj.booking();
        obj = new Flight();
        obj.booking();
        
        System.out.println("\nConcept: An Interface defines a contract that implementing classes must follow, enabling multiple inheritance of behavior.");
        System.out.println("An interface in Java is a blueprint that defines a set of methods a class must implement.\r\n"
        		+ "It is used to achieve abstraction and multiple inheritance by specifying behavior without providing full implementation.");
    }
}