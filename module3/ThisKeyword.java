package module3;

public class ThisKeyword 
{
		double salary;
		String name;
		int employeeId;
		void employeeDetails(String name, int employeeId, double salary)
		{
			this.salary=salary;
			this.name=name;
			this.employeeId=employeeId;
		}
		public static void main(String[] args) 
		{
			ThisKeyword t1=new ThisKeyword();
			t1.employeeDetails("Surya", 20, 10.10);

			System.out.println(t1.name);
			System.out.println(t1.salary);
			System.out.println(t1.employeeId);
		}
		
		
	}

