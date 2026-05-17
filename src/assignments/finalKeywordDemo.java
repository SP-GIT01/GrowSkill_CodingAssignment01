/*
9.  Final Keyword
		Create a class Bank with a final variable IFSC and final method showIFSC().
		Try creating a subclass HDFCBank and attempt overriding the final method (should show compile-time restriction).
		Create a main method to demonstrate usage.
 */

package assignments;
class Bank {
    final String IFSC = "BANK0001234";

    final void showIFSC() {
        System.out.println("Bank IFSC Code: " + IFSC);
    }
}

class HDFCBank extends Bank {
    // Attempting to override showIFSC() would cause a compile-time error
    /*void showIFSC() 
    { 
    	System.out.println("New IFSC"); 
    }*/ 
}

public class finalKeywordDemo {
    public static void main(String[] args) {
    	System.out.println("Attempting to override the Parent's FINAL METHOD -showIFSC(), would cause following compile-time error \r\n"
    			+"- Multiple markers at this line\r\n"
    			+ "	- Cannot override the final method from Bank\r\n"
    			+ "	- overrides assignments.Bank.showIFSC");
    	
        HDFCBank branch = new HDFCBank();
        branch.showIFSC();
        System.out.println("Since HDFCBank (Child class) could not override the method (because it is final), Java uses the inherited method from Bank");
        
        System.out.println("Concept: The 'final' keyword prevents variables from being modified and methods from being overridden by subclasses.");
        
    }
}