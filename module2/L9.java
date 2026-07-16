package module2;

import java.util.Scanner;

class L10
{
        void login()  
        {
                System.out.println("Login with Email id");
        }
}
public class L9 extends L10
{
        void login()
        {
                        System.out.println("Login with Mobile No");
        }
        public static void main(String[] args) 
        {
        	Scanner s1=new Scanner(System.in);
        	System.out.println("Please enter login Type Email/Mobil: ");
        	String s2=s1.next();
                if(s2.equalsIgnoreCase("Email"))
                {
                        L10 l1=new L10();
                        l1.login();
                }
                else
                {
                        L9 l2=new L9();
                        l2.login();
                }
                
        }
}
