package PracticeOne;

public class GptClass {

	 

	    public static void main(String[] args) {

	    	int[] arr3 = {6, 11, 4, 9, 20, 3, 8};

	    	int evenSum = 0;
	    	int oddSum = 0;

	    	for (int i4 = 0; i4 < arr3.length; i4++) {

	    	    if (arr3[i4] % 2 == 0) {
	    	        evenSum = evenSum + arr3[i4];
	    	    } else {
	    	        oddSum = oddSum + arr3[i4];
	    	    }
	    	}

	    	System.out.println("Sum of even numbers = " + evenSum);
	    	System.out.println("Sum of odd numbers = " + oddSum);

	    }
	

}

