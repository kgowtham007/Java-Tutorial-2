//A Program to display details of a book in library
public class Book 
{
	String title,author;
	int price;
    	void display()
    	{
        	System.out.println("Title  : " + title);
        	System.out.println("Author : " + author);
        	System.out.println("Price  : " + price);
	}	
	public static void main(String args[])
	{
		Book b1 = new Book();
		b1.title= "THE GOOD LIFE";
		b1.author= "~ William";
		b1.price = 230;
		b1.display();
	}
}