//A Program to display student details.
public class Student2 
{
	String name;
	int reg_no;
    	void display()
    	{
        	System.out.println("Name    : " + name);
        	System.out.println("Register No.: " + reg_no);
	}	
	public static void main(String args[])
	{
		Student2 s1 = new Student2();
		s1.name= "Gowtham";
		s1.reg_no = 231;
		s1.display();
	}
}