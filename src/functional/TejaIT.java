package functional;
@FunctionalInterface
public interface TejaIT {                           // @functional interface only override one abstract method  and multiple defualt static methods
	
	public abstract String tagline(String value);
	public static void main(String[] args) {
		// anonumus inner type
		TejaIT t1= new TejaIT() {

			@Override
			public String tagline(String val) {
			
				return "Teja IT".concat(" "+val);
			}
			
			
			
		};
	
		String tagline= t1.tagline("your java stop");
		System.out.println(tagline);
		System.out.println("=========================");
		
		
		TejaIT t2= val ->  "Teja IT".concat(" "+val);             // for this lamda we no need to have ()  between {}
			                                                      // we no need to write method name 
		                                                          // we no need to write return type return value 
			
			
			
		
	
		String tagline2= t2.tagline("your java stop");
		System.out.println(tagline2);
			
			
		
		
		
	}
	


}
