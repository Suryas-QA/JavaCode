package module2;

public class MutableString 
{
	public static void main(String[] args) 
	{
		String a="Manual"; // immutable we can't change
		a.concat("Testing");
		String b=a.concat("Testing");
		System.out.println(b);
		
		
		//Up casting teaching
		
		Object o1=new MutableString();
		Object o2=(Object)new MutableString();
	} 
	

}
