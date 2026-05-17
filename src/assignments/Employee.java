/*
1.Encapsulation + Getter/Setter	
	WAP in Java
	Create a class named Employee with private instance variables empId, empName, and salary.
	Provide public getters and setters for all variables.
	Create a method displayDetails() to print employee details.
	Create an object in the main method and assign values using setters then display them.
*/

package assignments;

class Employee {
	private int empId;
	private String empName;
	private double salary;
	
	//Setter method to assign Employee ID
	public void setEmpId(int empId)
	{
		this.empId = empId;
	}
	
	//Getter method to return Employee ID
	public int getEmpId() // int data type as we need to pass empId
	{
		return empId;
	}
	
	//Setter method to assign Employee Name
	public void setEmpName(String name)
	{
		empName = name;
	}
	
	//Getter method to return Employee Name
	public String getEmpName()
	{
		return empName;
	}
	
	//Setter method to assign Employee Salary
	public void setEmpSalary(double sal)
	{
		salary = sal;
	}
	
	//Getter method to return Employee Salary
	public double getEmpSalary()
	{
		return salary;
	}
	
	//Method to display all the details
	public void displayInfo()
	{
		System.out.println("Employee ID = "+ empId + "\nEmployee Name = " + empName + "\nMonthly Salary = "+ salary);
	}

	public static void main(String[] args) {
		// object declaration
		Employee emp1 = new Employee();
		
		//Setting values to one object
		emp1.setEmpId(101);
		emp1.setEmpName("ABCD");
		emp1.setEmpSalary(50000);
		
		//Displaying Employee Information
		emp1.displayInfo();
		

	}

}
