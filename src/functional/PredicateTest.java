package functional;

import java.util.function.Predicate;

public class PredicateTest {
	public static void main(String[] args) {
		Predicate<Integer> p1= new Predicate<Integer>() {
			
			@Override
			public boolean test(Integer t) {
			
				return 10/2==5;
			}
		};
		Boolean result  =p1.test(10);
		System.out.println(result);
		System.out.println("========================");
Predicate<String> p2=  t-> t.length()==8;
			
		
		Boolean result2  =p2.test("nageena");
		System.out.println(result2);
		
	}

}
