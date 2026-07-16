package Practice2;

import java.util.Date;

public class DateProgram 
{
	public static void main(String[] args) 
	{
		Date d=new Date();
		System.out.println(d.getTime());
		
		Date d2=new Date(d.getTime()+(1000*60*60*24*1));
		System.out.println(d2);
		
		String dateformat=d.toString();
		String date=dateformat.substring(8, 10);
		String month=dateformat.substring(4, 7);
		String day=dateformat.substring(0, 3);
		String hour=dateformat.substring(11, 13);
		String min=dateformat.substring(14, 16);
		String sec=dateformat.substring(17, 19);
		String year=dateformat.substring(dateformat.length()-4);
		System.out.println(date.concat(day).concat(month).concat(year));




	}

}
