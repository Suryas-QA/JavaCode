package module2;
public class ReverseString 
{
	public static void main(String[] args) 
	{
		String a="AUTOMATION";
		String output="";//empty
		
		for(int i=a.length()-1;i>=0;i--) // a.length so if we write this we can write at string any word
		{
			char c1=	a.charAt(i);
			output=output+c1;
		
		}
		System.out.println("Input is:"+a);
		System.out.println("Output is:"+output);

		/*i=3,c1=o,output=o
		 *i=2,c1=t;output=o+t=ot
		 *i=1,c1=u,output=ot+u=otu
		 *i=0,c1=a,output=otu+a=otua
		 */
		
	}
}
		