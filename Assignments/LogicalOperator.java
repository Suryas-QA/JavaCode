package Assignments;

public class LogicalOperator 


{
	public static void main(String[] args) 
	{
	int a=100;
	int b=200;
	int c=300;
	
	if(b>a && c>b)
	{
		System.out.println("Statment 1"); 
	}
	if (c>a || a>b)
	{
		System.out.println("Statment 2"); 
	}
	if(!(a>b && a<b))
	{
    System.out.println("Stament 3");
	}

	if (!(a>b || b>c))
	{
		System.out.println("Statmetn 4");
	}
}
}



