package module2;

import module1.ArithmaticOperators;

public class AccessSpecifier1 extends ArithmaticOperators

{
  public static void main(String[] args) 
  {
	add(); 
	sub();//when we have relation with other class s+we can directly call the method name if it is a static
	ArithmaticOperators.add();
	ArithmaticOperators a2=new ArithmaticOperators();
	System.out.println(a2.java);
  
  }
}
