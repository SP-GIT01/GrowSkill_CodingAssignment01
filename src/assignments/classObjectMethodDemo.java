/*
11.Class + Object + Method
		Create a class Library with an instance variable libraryName.
		Create a default constructor to print "Welcome to the Library!".
		Create a method showLocation() which prints "This library is located in Mumbai".
		Create an object in main() and call both.
 */

package assignments;

class Library {
    String libraryName = "This is Library";

    Library() {
    	//System.out.println(libraryName); 1st method to print LibraryName
        System.out.println("Welcome to the Library!");
    }

    void showLocation() {
    	//System.out.println(libraryName); 2nd method to print LibraryName
        System.out.println("This library is located in Mumbai.");
    }
}

public class classObjectMethodDemo {
    public static void main(String[] args) {
        Library obj = new Library();
        obj.showLocation();
        System.out.println(obj.libraryName); //3rd method to print LibraryName
        System.out.println("\nConcept: A Class is a blueprint, and an Object is an instance. Constructors initialize objects upon creation.");
        
    }
}