//A Program to display student details.
public class Student3 
{
	String name;
	int age;
	Student3(String Studentname, int Studentage)
	{
		name = Studentname;
		age = Studentage;
	}
    	void display()
    	{
        	System.out.println("\nName : " + name);
        	System.out.println("Age  : " + age);

	}	
	public static void main(String args[])
	{
		Student3 s1 = new Student3("Gowtham", 18);
		Student3 s2 = new Student3("Pari", 18);
		s1.display();
		s2.display();
	}
}