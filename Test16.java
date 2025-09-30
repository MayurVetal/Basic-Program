package javaprograms;

public class Test16 {
	

	    public static void main(String[] args) {
	        // Define the array
	        int[] numbers = {10, 15, 22, 33, 40, 55, 60, 71};

	        System.out.println("Even numbers in the array:");
	        for (int num : numbers) {
	            if (num % 2 == 0) {
	                System.out.print(num + " ");
	            }
	        }

	        System.out.println("\nOdd numbers in the array:");
	        for (int num : numbers) {
	            if (num % 2 != 0) {
	                System.out.print(num + " ");
	            }
	        }
	    }
	}


