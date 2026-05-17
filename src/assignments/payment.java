/*
 6. Interface Implementation
		Create an interface Payment with a method makePayment().
		Create two classes UPI and CreditCard implementing this interface and define their own payment messages.
		Call the method through interface reference.
 */

package assignments;

interface payment { // interface implementation
	
	void makePayment(); // abstract method 
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		payment obj1 = new upi(); //Creating an interface reference for UPI object
		obj1.makePayment();
		
		payment obj2 = new creditCard(); //Creating an interface reference for Credit Card object
		obj2.makePayment();
	}

}

class upi implements payment
{
	public void makePayment()
	{
		System.out.println("UPI Payment");
	}
}

class creditCard implements payment
{
	public void makePayment()
	{
		System.out.println("Credit Card Pament");
	}
}

 