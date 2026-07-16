package module2;
interface T1
{
        void k1();
}//100%
abstract class J121 implements T1
{
        static void m1()
        {
                System.out.println("I am exposing this logic");
        }
        void m2()
        {
                System.out.println("I am exposing this logic");
        }
        abstract void m3();
}//33%
public class J12 extends J121
{
        public static void main(String[] args)
        {
                
        }

        public void k1() 
        {
                System.out.println("Real Logic will be here");
        }
        void m3() 
        {
                System.out.println("Real Logic will be here");
        }
}
