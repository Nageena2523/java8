package streams;

import java.util.LinkedHashMap;
import java.util.Map;

public class charString {
	public static void main(String[] args) {
		
		
		
		String str= "java";
		Map<Character, Integer>map= new LinkedHashMap<Character, Integer>();
		for(char ch:str.toCharArray()) {
			map.put(ch, map.getOrDefault(ch, 0)+1);
			
		}
		System.out.println(map);
		
	


	
}
}

