package Practice2;

public class Encapsulation 
{
	
	private double salary=20.1;
	private String name="Surya";
	private int age=29;
	
	public double getSalary() 
	{
		return salary;
	}

	public void setSalary(double salary) 
	{
		this.salary = salary;
	}

	public String getName() 
	{
		return name;
	}

	public void setName(String name) 
	{
		this.name = name;
	}

	public int getAge() 
	{
		return age;
	}

	public void setAge(int age) 
	{
		this.age = age;
	}
	
	public static void main(String[] args) 
	{
		Encapsulation e=new Encapsulation();
		e.setAge(27);
		e.setName("Saran");
		e.setSalary(22.1);
		
		System.out.println(e.getAge());
		System.out.println(e.getName());
		System.out.println(e.getSalary());

	}

}
