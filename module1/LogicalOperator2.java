package module1;
public class LogicalOperator2 
{
        public static void main(String[] args) 
        {
                int a=100;
                int b=20;
                int c=400;
                if(!(a>50 && b==a))  //AND means bOTH
                {
                        System.out.println("Statemenet 1");
                }                          
                if(!(a>50 || b>=c))  //OR means either
                {
                        System.out.println("Statemenet 3");
                }
        }
}
