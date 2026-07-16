package module2;

public class StringProgram2 
{
	public static void main(String[] args) 
	{
		String s1="Manual Testing";
		//check if the String starts with M
		System.out.println(s1.matches("M(.*)"));
		//check if the String ending  with g
		System.out.println(s1.matches("(.*)g"));
		//check if the String has test in it using matches
		System.out.println(s1.matches("(.*)Test(.*)"));// to check any specific word on the same line
		
		System.out.println(s1.matches("m(.*)"));
		 
		
	}

}
