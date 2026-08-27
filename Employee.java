//A Program to display Employee details.
public class Employee 
{
	String name;
	int id;
	Employee(String Employeename, int Employeeid)
	{
		name = Employeename;
		id = Employeeid;
	}
    	void display()
    	{
        	System.out.println("\nName : " + name);
        	System.out.println("ID  : " + id);

	}	
	public static void main(String args[])
	{
		Employee e1 = new Employee("Gowtham", 769);
		Employee e2 = new Employee("Pari", 1849);
		e1.display();
		e2.display();
	}
}