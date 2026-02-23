package logical;

public class Primenumbers {
	public static void main(String[] args) {
		int arr1[]= {2,7,3,5,4,8,10,12,17};
		
	
	for (int j = 0; j < arr1.length; j++) {

        int num = arr1[j];
        boolean isPrime = true;

        if (num <= 1) {
            isPrime = false;
        } else {
            for (int k = 2; k <= Math.sqrt(num); k++) {
                if (num % k == 0) {
                    isPrime = false;
                    break;
                }
            }
        }

        if (isPrime) {
            System.out.println("Prime number: " +num);
        } else {
            System.out.println("not Prime number: " +num);
        }
    }
}

}













}
