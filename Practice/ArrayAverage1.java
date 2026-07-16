package Practice;


public class ArrayAverage1 
{
	public static void main(String[] args) 
	{
		double [] d= {10,20,30};
		double sum=0;
		
		double average;
		
		for(int i=0;i<d.length;i++)
		{
			sum=sum+d[i];
		}
		System.out.println(sum);
		average=sum/d.length;
		System.out.println(average);
		
	}

}
