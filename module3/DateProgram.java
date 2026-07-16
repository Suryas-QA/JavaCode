package module3;

import java.util.Date;

public class DateProgram 
{
	public static void main(String[] args) 
	{
		Date d1=new Date();
		System.out.println(d1.getTime());
		Date d2=new Date(d1.getTime()+(1000*60*60*24*0));
		System.out.println(d2);
		
		String dateformat=d2.toString();
		String date=dateformat.substring(8, 10);
		String month=dateformat.substring(4, 7);
		String year=dateformat.substring(dateformat.length()-4);
		String hour=dateformat.substring(11, 13);
		String min=dateformat.substring(14, 15);
		String sec=dateformat.substring(17, 19);
		
		System.out.println(date.concat(month).concat(year));
		
		System.out.println(date.concat(month).concat(year).concat(hour).concat(min).concat(sec));

		
	}

}
