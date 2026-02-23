package functional;

public class RunnableTest {
	public static void main(String[] args) {
		Runnable r= new Runnable() {
			
			@Override
			public void run() {
				System.out.println("thead is running");
				
			}
		};
		 Thread t = new Thread(r);
	        t.start();
		
		System.out.println("===================");
Runnable r1= ()-> System.out.println("thread is running");
				
			
	
		
	 Thread t1 = new Thread(r1);
        t1.start();

       

	
	             
	             
	            
	         	     
	         	
	             
	}
	            

}
