package javaprograms;

public class Test17 {
	public static void main (String[]args) {

	    
	        // Define two 2D arrays (matrices)
	        int[][] matrix1 = {
	            {1, 2, 3},
	            {4, 5, 6}
	        };

	        int[][] matrix2 = {
	            {7, 8, 9},
	            {10, 11, 12}
	        };

	        // Get the dimensions
	        int rows = matrix1.length;
	        int cols = matrix1[0].length;

	        // Create a matrix to store the sum
	        int[][] sum = new int[rows][cols];

	        // Perform matrix addition
	        for (int i = 0; i < rows; i++) {
	            for (int j = 0; j < cols; j++) {
	                sum[i][j] = matrix1[i][j] + matrix2[i][j];
	            }
	        }

	        // Display the result
	        System.out.println("Sum of the two matrices:");
	        for (int i = 0; i < rows; i++) {
	            for (int j = 0; j < cols; j++) {
	                System.out.print(sum[i][j] + " ");
	            }
	            System.out.println();
	        }
	    }
	}


