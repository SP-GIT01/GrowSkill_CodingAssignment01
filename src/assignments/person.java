/*
 7. Use of super keyword
		Create a class Person with a constructor that prints "Person Created".
		Create a subclass Student that calls the parent constructor using super() and prints "Student Created".
		Create an object and observe the order of execution.
*/

package assignments;

 class person {
	person()
	{
		System.out.println("Person Created!!");
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		student obj = new student();
		System.out.println("\n*****Observation & Order of Execution*****\r\n"
				+ "When you run the code above, the output will be:\r\n"
				+ "\r\n"
				+ "Person Created\r\n"
				+ "\r\n"
				+ "Student Created\r\n"
				+ "\r\n"
				+ "***Why does this happen?***\r\n"
				+ "Constructor Chaining: In inheritance, the parent must be \"built\" before the child can add its specific features. \nEven if you don't explicitly write super(), the compiler automatically inserts it as the first line of the subclass constructor.\r\n"
				+ "\r\n"
				+ "The super Rule: The call to super() must always be the first statement in the subclass constructor. \nYou cannot print \"Student Created\" and then call the parent constructor afterward.");

	}

}

class student extends person
{
	student()
	{
		super();
		System.out.println("Student Created !!!");
	}
}