//A Program to calculate students marks details.
import java.util.Scanner;
public class Student4 
{
	double total, average, sub1, sub2, sub3;
	Scanner sc = new Scanner (System.in);
	void input()
	{
		System.out.print("Enter Sub1 Marks: ");
		sub1= sc.nextDouble();
		System.out.print("\nEnter Sub2 Marks: ");
		sub2= sc.nextDouble();
		System.out.print("\nEnter Sub3 Marks: ");
		sub3= sc.nextDouble();
	}
	void calculate()
	{
		total = sub1 + sub2 + sub3;
		average = total /3.0;
	}
    	void display()
    	{
        	System.out.println("\nTotal   : " + total);
        	System.out.println("Average : " + average);

	}	
	public static void main(String args[])
	{
		Student4 s1 = new Student4();
		s1.input();
		s1.calculate();
		s1.display();
	}
}