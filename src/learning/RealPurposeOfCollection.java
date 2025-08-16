package learning;

import java.util.HashMap;
import java.util.Map;

/**
 * Inherit Map for caching
 */
public class RealPurposeOfCollection 
{
	public static void main(String[] args) {
		Map<String, Integer> stringLength = new HashMap<>();
	
		stringLength.computeIfAbsent("jhon", (s) -> s.length() -1);
		
		System.out.println(stringLength.get("jhon"));
		
		stringLength.put("jhon", 5);
		
		System.out.println(stringLength.get("jhon"));
		
		stringLength.computeIfPresent("jhon", (k, v) -> k.length());
		
		System.out.println(stringLength.get("jhon"));
	}
}
