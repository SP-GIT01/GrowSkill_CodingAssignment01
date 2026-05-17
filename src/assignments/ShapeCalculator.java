/*
24.WAP in Java 
	Create a Class named Shape with length as instance variable  , create three methods as square , rectangle , circle 
	and find out their respective areas 
	Create a object in main method and call these different methods with the instance of object 
 */

package assignments;

class Shapes {
    double length;

    void squareArea(double l) {
        System.out.println("Square Area: " + (l * l));
    }

    void rectangleArea(double l, double b) {
        System.out.println("Rectangle Area: " + (l * b));
    }

    double circleArea(double r) {
        return((3.14 * r * r));
    }
}

public class ShapeCalculator {
    public static void main(String[] args) {
        Shapes obj = new Shapes();
        obj.squareArea(5);
        obj.rectangleArea(5, 10);
        System.out.println("Circle Area: " + obj.circleArea(7));
        System.out.println("Concept: Demonstrating multiple methods within a class to perform specific calculations using object instances.");
        
    }
}