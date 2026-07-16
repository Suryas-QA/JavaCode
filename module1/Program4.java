package module1;

public class Program4 

{
	void add()
	{
		System.out.println("Non Static Valid Method");
	}	
    void sub()
    {	
    	System.out.println("Non Static Valid Method 2");
    }   	
	public static void main(String[] args) {
		
		Program4 P=new Program4();
		P.add();
		P.sub();
		
	}

}
