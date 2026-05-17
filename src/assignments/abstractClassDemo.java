/*
 17. Abstract Class + Real Usage
		Create an abstract class Employee with:
			abstract method: calculateSalary()
			concrete method: employeeDetails()
		Subclass FullTimeEmployee and PartTimeEmployee implementing salary calculation logic differently.

 */

package assignments;

abstract class Employee1 {
	abstract void calculateSalary();
    void employeeDetails() {
        System.out.println("Accessing employee records -->");
    }
    
}

class FullTimeEmployee extends Employee1 {
    void calculateSalary() {
    	System.out.println("FullTimeEmployee Salary: Monthly fixed pay + Benefits."); 
    }
}

class PartTimeEmployee extends Employee1 {
    void calculateSalary() { 
    	System.out.println("PartTimeEmployee Salary: Hourly wage * Hours worked."); 
    }
}

public class abstractClassDemo {
    public static void main(String[] args) {
                
        Employee1 emp1 = new FullTimeEmployee(); 
        emp1.employeeDetails();
        emp1.calculateSalary();
        
        Employee1 emp2 = new PartTimeEmployee();
        emp2.employeeDetails();
        emp2.calculateSalary();
        
        System.out.println("\nConcept: Abstraction focuses on 'what' an object does rather than 'how'. Abstract classes cannot be instantiated.");
    }
}