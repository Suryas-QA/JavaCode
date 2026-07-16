package module1;
public class LogicalOperator1 
{
        public static void main(String[] args) 
        {
                int a=100;
                int b=20;
                int c=400;
                if(a>50 && b==a)  //AND means bOTH
                {
                       System.out.println("Statemenet 1");
                }
                if(a!=c || c>a)
                {
                        System.out.println("Statemenet 2");
                }
                
        }
}