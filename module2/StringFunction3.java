package module2;
public class StringFunction3 
{
	public static void main(String[] args) 
	{
			String a="Manual Testing is Evergreen";
			
			System.out.println(a.substring(7));//from this index till last index will be your answer
			System.out.println(a.substring(0, 3));//from start index till last index-1 will be your answer
		System.out.println(a.substring(7,14)); //-1 will be your answer
		System.out.println(a.substring(15, 17));
	}
}
					