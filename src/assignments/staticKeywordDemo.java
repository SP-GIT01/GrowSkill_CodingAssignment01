/*
 10. Static Keyword
		Create a class Student having static variable collegeName and instance variables name and rollNo.
		Write a method to print both static and instance data.
		Create multiple objects to show static value remains constant.
 */

package assignments;

class Student1 {
    String collegeName = "JAVA University";
    String studentName;
    int rollNo;

    Student1(String name, int roll) {
        studentName = name;
        rollNo = roll;
    }

    void displayInfo() {
        System.out.println("College: " + collegeName + " | Name: " + studentName + " | Roll No: " + rollNo);
    }
}

public class staticKeywordDemo {
    public static void main(String[] args) {
        Student1 s1 = new Student1("ABCD", 101);
        Student1 s2 = new Student1("PQRS", 102);

        s1.displayInfo();
        s2.displayInfo();
        
        System.out.println("Concept: Static variables are shared among all instances of a class, belonging to the class rather than any specific object.");
    }
}
