/*
22.Final Keyword + Constant
		Create a class GovernmentRules with a final variable MAX_WORKING_HOURS = 8
		Try modifying it inside main and observe compile-time restriction.
 */

package assignments;

class GovernmentRules {
    final int MAX_WORKING_HOURS = 8;
}

public class finalConstantDemo {
    public static void main(String[] args) {
        
        GovernmentRules obj = new GovernmentRules();
        System.out.println("Max Hours: " + obj.MAX_WORKING_HOURS);
        
        //obj.MAX_WORKING_HOURS = 10; // This would cause a compile-time error "The final field GovernmentRules.MAX_WORKING_HOURS cannot be assigned"
        System.out.println("Concept: A final variable acts as a constant; its value cannot be changed once assigned.");
        
    }
}