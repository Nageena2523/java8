package logical;

public class PrintCharacters {
	
	public static void main(String[] args) {
		String val="your java stop";
		int count= 0;
		for(int i=0;i<val.length();i++) {
			System.out.println(val.charAt(i));
			char ch= val.charAt(i);
			if(ch=='a') {
				System.out.println(ch);
				count++;
			}
		}
		System.out.println(count);
		
		
		 for(String words:val.split(" ")) {
			System.out.println(words);
			
		}
		
		
			
		}
	}


