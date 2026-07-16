package module2;

class SensitiveInformation
{
	private int age=29;

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}
}
public class GetSet 
{
	public static void main(String[] args)
	{
		SensitiveInformation s1=new SensitiveInformation();
		s1.setAge(90);
		System.out.println(s1.getAge());
	}

}
