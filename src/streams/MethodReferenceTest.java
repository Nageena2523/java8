package streams;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

public class MethodReferenceTest {
	public static void main(String[] args) {
		List<Integer> list  = Arrays.asList(12,13,15,2,6,4,8,10,20);
		list.stream()
		     .filter(x->x%2==0)
		     .map(x->x+2)
		     .forEach(System.out::println);
		System.out.println("======using static methods===========");
		//using lambda
		list.stream()
		.filter(x->Reference.even(x))
		.map(x->Reference.addition(x))
		.forEach(System.out::println);
	System.out.println("=======================");	
		list.stream()
		.filter(Reference::even)
		.map(Reference::addition)
		.forEach(System.out::println);
		System.out.println("============instancemethod==============");
		Reference ref= new Reference();
		list.stream()
		 .filter(x->ref.odd(x))
		 .map(x->ref.multiply(x))
		 .forEach(System.out::println);
		
		list.stream()
		.filter(ref::odd)
		.map(ref::multiply)
		.forEach(System.out::println);
		System.out.println("======arbitory method reference=================");
		  List<String>  list2  =Arrays.asList("ramu","somu","suresh","ramesh","somesh");
		  list2.stream()
		       .filter(x->x.contains("u"))
		       .map(x->x.toUpperCase())
		       .forEach(System.out::println);
		  list2.stream()
		  .filter(x->x.contains("u"))
		  .map(String::toUpperCase)
		  .forEach(System.out::println);
		  System.out.println("====newobject===========================");
		  
		           // input   //output 
		 // Function<Integer, Student> fun= t-> new Student(t);
		  Function<Integer, Student> fun= Student::new;
		  Student stu= fun.apply(101);
		  System.out.println(stu);
		  
		  
		  
		  
		  
	}

}
