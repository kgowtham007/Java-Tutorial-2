//A Program to calculate the area of a rectangular ground
import java.util.Scanner;
public class Rectarea 
{
	double area, length, breadth;
	Scanner sc= new Scanner(System.in);
	void input()
	{
		System.out.print("Enter Length: ");
		length=sc.nextDouble();
		System.out.print("\nEnter Breadth: ");
		breadth= sc.nextDouble();
	}
	void calculate()
	{
		area= length*breadth;
	}
    	void display()
    	{
        	System.out.println("\nArea: " + area);
	}	
	public static void main(String args[])
	{
		Rectarea r1 = new Rectarea();
		r1.input();
		r1.calculate();
		r1.display();
	}
}