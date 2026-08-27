//A Program to convert Celcius to Fahrenheit and display both
import java.util.Scanner;
public class Temperature 
{
	double celcius, Fahrenheit; 
	Scanner sc = new Scanner (System.in);
	void input()
	{
		System.out.print("Enter your Temperature: ");
		celcius= sc.nextDouble();
	}
	void calculate()
	{
		Fahrenheit = (((9.0/5.0) * celcius ) + 32.0);
	}
    	void display()
    	{
        	System.out.println("\nCelcius   : " + celcius + " C");
        	System.out.println("Fahrenheit : " + Fahrenheit + " F");

	}	
	public static void main(String args[])
	{
		Temperature t1 = new Temperature();
		t1.input();
		t1.calculate();
		t1.display();
	}
}