package module2;

public class StringProblem 
{
	public static void main(String[] args) 
	{
		String a="HelloJava";// it is getting stored inside pool area
		String b=new String("HelloJava");//Heap Memory
        String c="HelloJava";	//pool area

		System.out.println(a.equals(b)); //content
		System.out.println(a==b);// Address of 2 why because both are different storage
        
		System.out.println(a.equals(c)); //content
		System.out.println(a==c);
		} 
	

}
