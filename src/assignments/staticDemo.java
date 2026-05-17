/*
21.Static Concepts
		Create a class University with:
			static variable country = "India"
			instance variable universityName
		Print values using different objects to show static effect.
 */

package assignments;

class University {
    static String country = "India";
    String universityName;

    University(String name) {
        this.universityName = name;
    }

    void show() {
        System.out.println("University: " + universityName + " & Country: " + country);
    }
}

public class staticDemo {
    public static void main(String[] args) {
        
        University obj = new University("IIT");
        University obj1 = new University("NIT");
        obj.show();
        obj1.show();
        
        System.out.println("Concept: Static members are initialized only once and are common to all instances.");
        
    }
}