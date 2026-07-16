package module2;
final class L7
{
         void login()  //This method is not getting Overridden
        {
                System.out.println("Login with Email id");
        }
}
public class L6
{
         void login()  //This method is not getting Overridden
                {
        	
                        System.out.println("Login with Mobile no");
                }
        public static void main(String[] args) 
        {
                L6 l1=new L6();
                l1.login();
                
        }
}
