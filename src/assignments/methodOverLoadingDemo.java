/*
15. Method Overloading (Bank Scenario)
		Create a class LoanCalculator with two overloaded methods:
			calculateLoan(int amount)
			calculateLoan(int amount, double interestRate)
		Print loan details accordingly. Call both methods from main.
 */

package assignments;

class LoanCalculator {
    int calculateLoan(int amount) {
    	return amount;
    }

    void calculateLoan(int amount, double interestRate) {
        System.out.println("Calculating loan for " + amount + " at " + interestRate + "% interest.");
    }
}

public class methodOverLoadingDemo {
    public static void main(String[] args) {
             
        LoanCalculator obj = new LoanCalculator();
        System.out.println("Calculating loan for " + obj.calculateLoan(50000) + " at default 7% interest.");
        obj.calculateLoan(50000, 10.5);
        
        System.out.println("\nConcept: Method Overloading (Compile-time Polymorphism) allows multiple methods with the same name but different parameters.");
    }
}