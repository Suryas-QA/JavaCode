package Assignments;
public class StringFunction 
{
	public static void main(String[] args) 
	{
		String s1="surya";
		
		int count=s1.length();
		System.out.println(count);
		System.out.println(s1.toUpperCase());
		
		String s2="SURYA";
		System.out.println(s2.toLowerCase());
		
		String s3=" Surya Ram Shri ";
		
		System.out.println(s3.charAt(5));

		System.out.println(s3.trim());
	
		System.out.println(s3.concat("RR"));

		System.out.println(s1.equalsIgnoreCase("SURYA"));

	}

}
