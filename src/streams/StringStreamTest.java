package streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class StringStreamTest {
	
	public static void main(String[] args) {
		List<String>list = Arrays.asList("nageena","tazzu","taslema","joshna","harika","kumari","manogna","tazzu");
		list.stream()
	    .filter(y->y.startsWith("t"))
	    .map(y->y.concat("sk"))
		.sorted()
		.distinct()
		.limit(4)
		.skip(1)
		
		.forEach(y->System.out.println(y));
		System.out.println("======collect===================");
	List<String>name = list.stream().filter(y->y.endsWith("a")).collect(Collectors.toList());
	System.out.println(name);
	   
	               
	System.out.println("=========count===========================");
   long count	= list.stream().count();
     System.out.println(count);
     System.out.println("==========matchoperatins====================");
      boolean anymatch   = list.stream().anyMatch(y->y=="tazzu");
      System.out.println(anymatch);
     boolean allmatch =  list.stream().allMatch(y->y.length()==6);
     System.out.println(allmatch);
    boolean nonmatch = list.stream().noneMatch(y->y.length()==2);
      System.out.println(nonmatch);
      System.out.println("=======findoperations==================");
     Optional<String>    findany  =    list.stream().findAny();
     System.out.println(findany.get());
   Optional<String> findfirst = list.stream().findFirst();
    System.out.println(findfirst.get());
     System.out.println("======================");
     Optional<String> max = list.stream().max(String::compareTo);
     System.out.println(max.get());
     Optional<String> min = list.stream().min(String::compareTo);
     System.out.println(min.get());
     
      Optional<String>  longestSring    =list.stream().filter(y->y.length()!=0).max(String::compareToIgnoreCase);
      System.out.println(longestSring);
                        		   
     
//========================longeststring================
      String longest = list.stream()
    		  .max(Comparator.comparingInt(String::length))
    		  .orElse(null);
              
      System.out.println(longest); 
  
      
	
	}
	

}
