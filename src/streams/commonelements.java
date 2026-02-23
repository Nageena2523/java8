package streams;

import java.util.Arrays;
import java.util.List;

public class commonelements {
	public static void main(String[] args) {
	List<Integer>	l1      =Arrays.asList(1,2,3,4);
	List<Integer>	l2      =Arrays.asList(3,4,5,6);
	List<Integer> common=l1.stream()
			             .filter(l2::contains)
			             .toList();
	System.out.println(common);
			             
	boolean hasCommon = l1.stream().anyMatch(l2::contains);
	System.out.println(hasCommon);                  
	              
	               
	               
	                     
	             
	             
	            	 
	             }
	             
	}


