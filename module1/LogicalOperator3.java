package module1;

public class LogicalOperator3 

{
public static void main(String[] args) 

{
	int a=100;
	int b=20;
	int c=400;
	if(!((a>b || c>a)  && c==a))   // (!((true || true && false))
		                           // (!((true && false))
		                           // (!false)
		                           //true - program will execute 
		
	{
		System.out.println("Statment 1");
	}
	else
		
	{
     System.out.println("Statment 2");
     
	}
     
	}
	
}	


