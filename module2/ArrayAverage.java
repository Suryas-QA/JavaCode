package module2;
public class ArrayAverage 
{
	public static void main(String[] args) 
	
	{
		double [] array=new double [4];
		array[0]=6;
		array[1]=3;
		array[2]=5;
		array[3]=19;
		double sum=0;
		double average;
		for(int i=0;i<array.length;i++)
		{
			sum=sum+array[i];
		}
		System.out.println("Total:"+sum);
		average=sum/array.length;
		System.out.println("Average:"+average); 
		
	} 

}
