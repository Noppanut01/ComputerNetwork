import java.util.*;
public class TestHashMap{
	public static void main(String[] args){
		HashMap<String,  String> map = new HashMap<String, String>();
map.put("Bob", "012345");		
map.put("Bob2", "012345");		
map.put("Bob3", "012345");		
System.out.println("Bob : " + map.get("Bob"));
System.out.println("Bob2 : " + map.get("Bob2"));
System.out.println("Bob3 : " + map.get("Bob3"));
	}
}
