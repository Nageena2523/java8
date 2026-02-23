package logical;

public class FindevenNumbers {
	public static void main(String[] args) {
		
	
	int arr[]= {2,6,3,5,4,8,10,12,17};
    
    
    
   
   for(int i= 0;i<arr.length;i++) {
	   
	   if(arr[i]%2==0) {
		   System.out.println("even number:"+arr[i]);
	   }else  {
	   System.out.println("odd number:"+arr[i]);
	   }
		
		}
   int arr1[]= {2,7,3,5,4,8,10,12,17};
   
 
  for(int j=0;j<arr.length;j++) {
	  if(arr1[j]%2==1) {
		  System.out.println(" prime number:"+arr1[j]);
	  }else {
		  System.out.println(" not prime number"+arr1[j]);
	  }
       
        }
	}
	
	
}

	