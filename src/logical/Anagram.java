package logical;

import java.util.Arrays;

public class Anagram {
	public static void main(String[] args) {
		
	
	String name1= "pot";
	String name2= "top";
	
	if(name1.length()==name2.length()) {
		
 	char []ch1=name1.toCharArray();
	 char[]ch2 = name2.toCharArray();
	 Arrays.sort(ch1);    // b,e,g,i,n
	 Arrays.sort(ch2);   // b,e,g,i,n
	  boolean result  =Arrays.equals(ch1, ch2);
	  if(result=true) {
		  System.out.println("it is anagram");
	  }else {
		  System.out.println("it is not anagram");
	  }
	}//else {
		//System.out.println("it is not anagram");
	}

}
//}
