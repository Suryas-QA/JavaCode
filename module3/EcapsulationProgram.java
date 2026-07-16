package module3;
class SensitiveInformation
{
	private double salary=12.5;

	public double getSalary() 
	{
		return salary;
	}
	public void setSalary(double salary) 
	{
		this.salary = salary;
	}
	
	private int age=29;
	
	public int getAge()
	{
		return age;
	}
	public void setAge(int age)
	{
		this.age=age;
	}
	private String emailId="suryashri30@gmail.com";
	public String getEmailId()
	{
		return emailId;
	}
	public void setEmailId(String emailId)
	{
		this.emailId=emailId;
	}
	
}
public class EcapsulationProgram 
{
	public static void main(String[] args) 
	{
		SensitiveInformation s1=new SensitiveInformation();
		s1.setAge(90);
		s1.setEmailId("Glossysaran@gmail.com");
		s1.setSalary(13.5);
		System.out.println(s1.getAge());
		System.out.println(s1.getEmailId());
		System.out.println(s1.getSalary());
		
		
	}

}
