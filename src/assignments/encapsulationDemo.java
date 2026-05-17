/*
12.Encapsulation + Validation Logic
		Create a class Account with private variables accountHolderName and balance.
		Provide setters and getters, where:
				setBalance() should not accept negative values (print a warning).
		Create an object and update values through setters only.
 */

package assignments;
class Account {
    private String accountHolderName;
    private double balance;

    public void setAccountHolderName(String name) {
        accountHolderName = name;
    }

    public void setBalance(double amount) {
        if (amount >= 0) {
            balance = amount;
        } else {
            System.out.println("Warning: Balance cannot be negative!");
        }
    }
    
    public String getName()
    {
    	return accountHolderName;
    }

    public double getBalance() {
        return balance;
    }
}

public class encapsulationDemo {
    public static void main(String[] args) {
              
        Account obj = new Account();
        obj.setAccountHolderName("ABCD");
        obj.setBalance(-500); // Trigger validation
        obj.setBalance(1500);
        
        System.out.println(obj.getName()+"'s Final Balance: " + obj.getBalance());
        System.out.println("\nConcept: Encapsulation hides data using private variables and provides controlled access through public getter/setter methods.");
    }
}