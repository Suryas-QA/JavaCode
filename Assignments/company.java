package Assignments;

public class company {
	void display()
	{
		System.out.println("GRO");
	}
void display(String msg) {
	System.out.println("GRO," + msg+",1");
}
public static void main(String[] args) {
	company c=new company();
	c.display("hellow");
}
}
