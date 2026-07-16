package module2;
public class StringFunction1 
{
        public static void main(String[] args) 
        {
                String a="automation";
                int count=        a.length();
                System.out.println(count);
                
                System.out.println(a.charAt(6));//String follow indexing and indexing always start with 0
                //length is 10
                //index 0 to 9
                
                System.out.println(a.toUpperCase());
                
                String b="SCHOOL";
                System.out.println(b.toLowerCase());
                
                String c="       Ram Kumar Singh       ";
                System.out.println(c); // same name will execute
                System.out.println(c.trim());//**removes the extra space from the start of the string
                //and also from the end of the String but not from middle of the String
                String d="Ram       Kumar Singh              ";
                System.out.println(d);
                System.out.println(d.trim());//it will not remove middle of the space
                
                System.out.println(c.contains("Kumar"));
                
                System.out.println(a.equalsIgnoreCase("AUTOMATION"));
                System.out.println(a.concat(" Tesing"));
                System.out.println(a.equals("AUTOMATION"));


                
        }
}
					