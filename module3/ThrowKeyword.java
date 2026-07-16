package module3;

public class ThrowKeyword 
{
	public static void main(String[] args) throws NullPointerException,ArithmeticException
	{
		    if(1>1)
			{
			throw new NullPointerException("Fetcing the value from an empty cell");
			}
		    else
		    {
		    	throw new ArithmeticException("Infinity Can't be stored");
		    }
		
		
	}

}
