/*
 4. Method Overloading
		Create a class Calculator with overloaded methods add():
		add(int a, int b)
		add(double a, double b)
		Call both methods inside the main method and print results.
 */

package assignments;

public class calculator {
	
	 int add(int a, int b) {
	        return a + b;
	    }

	 double add(double a, double b) {
	        return a + b;
	    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		calculator obj = new calculator();

        System.out.println("Integer Addition: " + obj.add(10, 20));
        System.out.println("Double Addition: " + obj.add(5.5, 4.3));

	}

}
