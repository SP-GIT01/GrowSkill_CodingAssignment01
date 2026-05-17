/*
20.Aggregation (Has-A Relationship)
		Create a class Engine with a method engineInfo().
		Create a class Car that has-a Engine object and uses it to show engine details.
		Show aggregation in main method.
*/

package assignments;

class Engine {
    void engineInfo() { 
    	System.out.println("Engine Type: Petrol Engine."); 
    }
}

class Car {
    Engine carEngine; // Aggregation, calling another class without using inheritance

    Car(Engine e) {
        this.carEngine = e;
    }

    void showCarDetails() {
        System.out.print("Car status: Active. ");
        carEngine.engineInfo();
    }
}

public class aggregationDemo {
    public static void main(String[] args) {
        
        Engine obj = new Engine();
        Car obj1 = new Car(obj);
        obj1.showCarDetails();
        System.out.println("Concept: Aggregation represents a 'Has-A' relationship where one class contains a reference to an object of another class.");
        
    }
}