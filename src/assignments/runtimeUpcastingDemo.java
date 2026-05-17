/*
19.Polymorphism (Runtime + Upcasting)
		Create a class Camera with a method capture().
		Create a subclass DSLCamera that overrides the method.
		Use parent reference to call child object method (dynamic polymorphism).
 */

package assignments;

class Camera {
    String capture() { 
    	return("Standard photo captured."); 
    }
}

class DSLCamera extends Camera {
    @Override
    String capture() { 
    	return("High-resolution DSLR photo captured."); 
    }
}

public class runtimeUpcastingDemo {
    public static void main(String[] args) {
        
        Camera obj;
        obj = new DSLCamera(); // Upcasting
        System.out.println("Overriding the parent class method using child object, \n-"+ obj.capture());
        
        obj = new Camera();
        System.out.println("Calling the parent class method using parent object, \n-"+ obj.capture());
        System.out.println("Concept: Upcasting is assigning a subclass object to a parent class reference, leading to Runtime Polymorphism.");
        
    }
}