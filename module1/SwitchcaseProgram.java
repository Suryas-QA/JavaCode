package module1;

public class SwitchcaseProgram 

{
  public static void main(String[] args) 
  
  {
	  switch(5)
	  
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


	  }
	
}
}
