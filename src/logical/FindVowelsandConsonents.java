package logical;


public class FindVowelsandConsonents {
	public static void main(String[] args) {
		String  name= "yourjavastop";
		int count1=0;
		int count2=0;
		for(int i=0;i < name.length();i++) {
			char ch=name.charAt(i);
		
		  if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') {
			  
			  System.out.println("vowels ::"+ch);	
			  count1++;
			  
				}else if(ch!='a'||ch!='e'||ch!='i'||ch!='o'||ch!='u') {
					
					System.out.println("consonents ::"+ch);
				count2++;
				
			}
			
			
		}
		System.out.println("vowels count ::"+count1);
		System.out.println("consonents count ::"+count2);
		
		
		
	
	 
	}

}
