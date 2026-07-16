package module2;
class L2
{
        void login()  //This method is Overridden
        {
                System.out.println("Login with Email id");
        }
}
public class L1 extends L2
{
        void login()
        
        {
                super.login();//super keyword
                //with the help of super keyword you will be able to call the method
                //of parent class
                //It has to be written inside non static method only
                //since it is a keyword it can be written as 1st line 2nd line or any line
                System.out.println("Login with Mobile No");
        }
        public static void main(String[] args) 
        {
                L1 l1=new L1();
                l1.login();
                
        }
}			