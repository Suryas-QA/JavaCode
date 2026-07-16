package module2;
public class StringFunction2
{
	public static void main(String[] args) 
	{
			String a="Ram";

		System.out.println(a.concat(" Kumar Singh"));
		
		boolean b1=	a.equals("Ram");
		System.out.println(b1);
		boolean b2=	a.equals("ram");
		System.out.println(b2);
		
		boolean b3=	a.equalsIgnoreCase("ram");
		System.out.println(b3);
		
		String c="Automation Testing by MKT";
		boolean b4=	c.contains("Automation");
		System.out.println(b4);/*	a.contains(""); does this program contains automation and yes
				*/
		
	}
}
