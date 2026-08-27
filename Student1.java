//A Program to display student details.
public class Student1 
{
	String name, dept, college;
	int reg_no, study_year;
    	void display()
    	{
        	System.out.println("Name    : " + name);
        	System.out.println("Register No.: " + reg_no);
        	System.out.println("Department : " + dept);
		System.out.println("Year of Study : " + study_year);
		System.out.println("College : " + college);
	}	
	public static void main(String args[])
	{
		Student1 s1 = new Student1();
		s1.name= "Gowtham";
		s1.reg_no = 231;
		s1.dept= "CINTEL";
		s1.study_year= 2025;
		s1.college= "SRM University";
		s1.display();
	}
}