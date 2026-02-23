package streams;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;

public class FlatMapTest {
	public static void main(String[] args) {
		List<Integer> list1= Arrays.asList(1,3,4,5,5,8,9);
		List<Integer> list2= Arrays.asList(11,12,14,17,5,19,9);
		List<Integer> list3= Arrays.asList(20,24,25,55,28,29);
		
	List<List<Integer>>list	= Arrays.asList(list1,list2,list3);
	 list.stream()
	    .flatMap(x->x.stream())
	    .forEach(System.out::println);
	 
	 
	}

}
