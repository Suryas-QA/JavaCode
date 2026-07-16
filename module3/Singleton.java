package module3;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
public class Singleton {
	
	public static void main(String[] args) 
	{
	// Creating a singleton set
	Set<String> singletonSet = Collections.singleton("Java");
	System.out.println("Singleton Set: " + singletonSet);
	
	// Creating a singleton list
	List<String> singletonList = Collections.singletonList("Java");
	System.out.println("Singleton List: " + singletonList);
	
	Map <String,Integer>m1=Collections.singletonMap("Java", 100);
	System.out.println("Singleton Map: " + m1);

	// Trying to modify the collections will throw UnsupportedOperationException
	
	try 
	{
	singletonSet.add("Python");
	} 
	catch (UnsupportedOperationException e) 
	{
	System.out.println("Cannot modify Singleton Set");
	}
	try 
	{
	singletonList.add("Python");
	} 
	catch (UnsupportedOperationException e) {
	System.out.println("Cannot modify Singleton List");
	}
	
	
}
}

