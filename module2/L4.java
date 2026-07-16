package module2;
class L5
{
       final void login() // once we decide the method final we can't inherited
        {
                System.out.println("Login with Email id");
        }
}
public class L4 extends L5
{
        void login_Withmobileno()
        {
                System.out.println("Login with Mobile No");
        }
        public static void main(String[] args) 
        {
                L4 l1=new L4();
                l1.login();
                l1.login_Withmobileno();
        }
}			