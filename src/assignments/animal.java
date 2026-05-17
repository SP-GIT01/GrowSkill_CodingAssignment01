/*
 5. Abstraction using Abstract Class
		Create an abstract class Animal with an abstract method sound().
		Create two subclasses Dog and Cat and provide implementation for sound() method.
		Create objects and call sound() for each.
*/

package assignments;

abstract class animal { // class must be defined as "abstract" inorder to add abstract methods inside the class
	
	abstract void sound();  // Abstract method that must be implemented by all subclasses

	public static void main(String[] args) {
		
		dog obj = new dog();
		obj.sound();
		
		cat obj1 = new cat();
		obj1.sound();
		
	}

}
class dog extends animal // inheritance
{
	void sound()
	{
		System.out.println("Dog barks ! Bow Bow");
	}
	
}

class cat extends animal // inheritance
{
	void sound()
	{
		System.out.println("Cat meows!! Meow Meows");
	}
}