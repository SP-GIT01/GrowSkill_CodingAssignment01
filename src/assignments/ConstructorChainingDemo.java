/*
23.Constructor Chaining
	Create a class Mall with:
		Default constructor printing "Welcome to the Mall"
		Parameterized constructor calling default constructor using this()
	Demonstrate constructor chaining in main.
*/

package assignments;

class Mall {
    Mall() {
        System.out.println("Welcome to the Mall");
    }

    Mall(String name) {
        this(); // Calls the default constructor
        System.out.println("Visiting store: " + name);
    }
}

public class ConstructorChainingDemo {
    public static void main(String[] args) {
        
        Mall obj = new Mall("Apple Store");
        System.out.println("Concept: Constructor Chaining allows a constructor to call another constructor in the same class using this().");
        
    }
}