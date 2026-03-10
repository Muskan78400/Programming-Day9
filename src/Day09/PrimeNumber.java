package Day09;



public class PrimeNumber {

	public static void main(String[] args) {
		
		int base= 2;
		int power = 3;
		int pow =1;
			
			for (int i =1; i<=power; i++) {
				pow=pow*base;
			}
			System.out.println(pow);
		}
	
}

//Time Complexity --> Big O(n pow 2) 
//Space Complexity --> Big O(1)
