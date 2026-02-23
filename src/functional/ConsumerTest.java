package functional;

import java.util.function.Consumer;

public class ConsumerTest {
	public static void main(String[] args) {
		Consumer<String>con= new Consumer<String>() {

			@Override
			public void accept(String t) {
			
				System.out.println(t);
			}
		};
		con.accept("nageena");
		
		System.out.println("============================================");
		 
		Consumer<String>con1= t->System.out.println(t);
		                con1.accept("tazzu");
			
			  
			
			
			
		
		
		
	}

}
