package module1;
public class CombinationOfStaticNonStatic 
{
	static void add()
	{ 
		System.out.println("Addition Program");
	}
    static void sub()
    {   System.out.println("Subraction program");
    
    }
    void mul()
    {
    	System.out.println("Multiplication Program");
    }
    void div()
    {
    	System.out.println("Division Program");
    }
    CombinationOfStaticNonStatic()
    {
    	System.out.println("Constructor");
    }
public static void main(String[] args) 
	{
		System.out.println("Maind Method");
		add();
		sub();
		CombinationOfStaticNonStatic c1=new CombinationOfStaticNonStatic();
		c1.div();
		c1.mul();
		System.out.println(TypesOfVariablel.a); 
	}
}
