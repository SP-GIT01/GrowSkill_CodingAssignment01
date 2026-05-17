/*
14. Hierarchical Inheritance
		Create a class Course with a method courseInfo().
		Create subclasses Science, Commerce, and Arts each with their own method.
		Create objects of each and call methods to show hierarchy.
 */
package assignments;

class Course {
    void courseInfo() { System.out.println("Main Course. -- This is the PARENT CLASS"); }
}

class Science extends Course {
    void scienceMethod() { System.out.println("Science Batch -- This is one of the CHILD CLASS in HIERARCHIAL INHERITANCE"); }
}

class Commerce extends Course {
    void commerceMethod() { System.out.println("Commerce Batch -- This is another CHILD CLASS in HIERARCHIAL INHERITANCE"); }
}

class Arts extends Course {
    void artsMethod() { System.out.println("Arts Batch -- This is one the third CHILD CLASS in HIERARCHIAL INHERITANCE"); }
}

public class hierarchialInheritanceDemo {
    public static void main(String[] args) {
                
        Science sobj = new Science();
        Commerce cobj = new Commerce();
        Arts aobj = new Arts();
        sobj.courseInfo();
        sobj.scienceMethod(); // Child class calling parent class method using child's object
        cobj.commerceMethod();
        cobj.courseInfo();// Child class calling parent class method using child's object
        aobj.artsMethod();
        aobj.courseInfo();// Child class calling parent class method using child's object
        
        System.out.println("\nConcept: Hierarchical Inheritance is when multiple subclasses inherit from a single parent class.");
    }
}