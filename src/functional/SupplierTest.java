package functional;

import java.util.function.Supplier;

public class SupplierTest {
	
	public static void main(String[] args) {
		Supplier<Integer> s1= new Supplier<Integer>() {
			
			@Override
			public Integer get() {
			
				return 20*10;
			}
		};
		System.out.println(s1.get());
		System.out.println("=====================");
Supplier<Integer> s2=  ()-> 6*9;
			
		
		System.out.println(s2.get());
	}

}
