package streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.function.Function;
import java.util.stream.Collectors;

public class NumberStreamTest {
	
	
	public static void main(String[] args) {
		List<Integer> list= Arrays.asList(12,3,7,9,13,11,18,19,13,87,56,45,34,1,2,9,18,13,15);
		              list.stream()
		              .filter(x->x%2==0)  // to apply the condition
		              .map(x->x*2)      //to apply the logic
		              .sorted()         // sorting objects
		              .distinct()       // does not allow duplicate
		              .limit(4)         // limit of objects
		              .skip(2)          // skip the objects
		              .forEach(x->System.out.println(x));
		              System.out.println("=================================");
		              list.stream().forEach(x->System.out.println(x));
		              System.out.println("========collect============================");
List<Integer>	oddlist	 = list.stream().filter(x->x%2!=0).collect(Collectors.toList());
               System.out.println(oddlist);
System.out.println("===================min======================");
      int min = list.stream().mapToInt(x->x).min().getAsInt();
      System.out.println("min::"+min);
      System.out.println("==========max====================");
       OptionalInt max  = list.stream().mapToInt(x->x).max();
       System.out.println("max::"+max.getAsInt());
       System.out.println("==========count=======================");
     long count  = list.stream().count();
     System.out.println(count);
      long sum   =list.stream().mapToInt(x->x).sum();
          System.out.println(sum);
           System.out.println("========match operations==================");
      boolean anymatch  = list.stream().anyMatch(x->x==2);
      System.out.println(anymatch);
       boolean allmatch  = list.stream().allMatch(x->x<100);
       System.out.println(allmatch);
      boolean nonmatch   =list.stream().noneMatch(x->x==2);
      System.out.println(nonmatch);
      System.out.println("=========findoperations====================");
   Optional<Integer> findany  = list.stream().findAny();
   System.out.println(findany.get());
   Optional<Integer>   findfirst  = list.stream().findFirst();
        System.out.println(findfirst.get());
  int secondhighestnumber  =list.stream()
                                .filter(x->x!=0)
                                .distinct()
                                .sorted(Comparator.reverseOrder())
                                .skip(1)
                                .findFirst().get();
        System.out.println("secondhighestnumber::"+secondhighestnumber);
        
        	
      

	}

}
