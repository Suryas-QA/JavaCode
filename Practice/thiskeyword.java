package Practice;

public class thiskeyword 

{
    String name;
    double salary;
    int employeeid;
    
    void employeedetails (String name, double salary, int employeeid)
    {
    	this.name=name;
    	this.salary=salary;
    	this.employeeid=employeeid;
    }
    public static void main(String[] args) 
    {
    	thiskeyword t1=new thiskeyword();
    	t1.employeedetails("Surya", 100.1, 2);
 		System.out.println(t1.name);
 		System.out.println(t1.salary);
 		System.out.println(t1.employeeid);

	}

}
