/*
 8.  Polymorphism (Dynamic Binding)
		Create a parent class Shape with a method area().
		Create subclasses Rectangle and Circle and override the area() method.
		Create a reference of Shape and assign objects of both subclasses one by one, calling area() each time.
 */

package assignments;
class Shape {
    void area() {
        System.out.println("Displaying area of a parent shape.");
    }
}

class Rectangle extends Shape {
    void area() { // Overriding area() method
    	int length = 10;
    	int breadth = 20;		
        System.out.println("Area of Rectangle: Length * Breadth = " + (length*breadth));
    }
}

class Circle extends Shape {
    void area() { // Overriding area() method
    	int radius = 10;
        System.out.println("Area of Circle: Pi * r * r = " + (3.14*radius*radius));
    }
}

public class dynamicBindingDemo {
    public static void main(String[] args) {
        Shape obj = new Shape(); // Parent reference
        obj.area();

        obj = new Rectangle();
        obj.area(); // Calls Rectangle's area

        obj = new Circle();
        obj.area(); // Calls Circle's area
        
        System.out.println("Concept: Dynamic Binding or Runtime Polymorphism allows a parent reference to call the overridden method of the object it points to at runtime.");
        
    }
}