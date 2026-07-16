package Practice2;

public class throwKeyword 
{
	public static void main(String[] args) 
	{
		if(1>1)
		{
			throw new NullPointerException("Fetching the value");
		}
		else
		{
			throw new ArithmeticException("Infinity can't be stored");
		}
		
	}

}
