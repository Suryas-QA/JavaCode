package Assignments;

public class Keyword2assert 
{
	public static void main(String[] args) 
	{
	int age=65;
	assert age>=18:"Your age must be 18 or older";
	
	System.out.println("You can vote");
	
	int marks=95;
    assert marks >= 0 && marks <=100: "Your marks must be 0 to 100";
    	
    	System.out.println("Marks are valid:"+ marks);

}
} 