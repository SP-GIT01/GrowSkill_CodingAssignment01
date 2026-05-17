/*
 2. Inheritance + Method Overriding
		Create a base class Vehicle with a method fuelType() which prints "Runs on fuel".
		Create a child class ElectricCar and override the fuelType() method to print "Runs on electricity".
		Create objects of both classes and call their respective methods.
 */

package assignments;

class Vehicle {
	// Method to display the fuel type
	public void fuelType()
	{
		System.out.println("Runs on Fuel");
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Vehicle obj1 = new Vehicle();
		ElectricCar obj2 = new ElectricCar();
		
		obj1.fuelType();
		obj2.fuelType();
	}

}
//Single Inheritance
class ElectricCar extends Vehicle
{
	//Method overriding as Parent and Child classes have same method 
	public void fuelType()
	{
		System.out.println("Runs on electricity");
	}
}
