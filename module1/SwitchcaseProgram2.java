package module1;

import java.util.Scanner;

public class SwitchcaseProgram2 

{
  public static void main(String[] args) 
  
  {
	  Scanner s1=new Scanner(System.in);
	  System.out.println("Please let us know which browser u want to launch");
	  System.out.println("Press 1 for Chrome");
	  System.out.println("Press 2 for Firefox");
	  System.out.println("Press 3 for Edge");
	  System.out.println("Press 4 for Safari");
	  System.out.println("Press 5 for operaMINI");

	  
	  switch(s1.nextInt())
	  
	  {
	  case 1: System.out.println("Launch Chrome Browser"); // if break statement is not there then all the program will execute
	          break;
	  case 2: System.out.println("Launch Firefox Browser");
	  break; 
	  case 3: System.out.println("Launch Edge Browser");
	  break;
	  case 4: System.out.println("Launch Safari Browser");
	  break;
	  case 5: System.out.println("Launch operaMINI Browser");
	  break;
	  
	  default:
		  System.out.println("Your Selection is wrong"); //without default also it will work
       s1.close();

	  }
	
}
}
