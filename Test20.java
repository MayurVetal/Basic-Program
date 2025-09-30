package javaprograms;

public class Test20 {
	
	    public static void main(String[] args) {
	        int[][] matrix = {
	            {1, 2, 3},
	            {4, 5, 6}
	        };

	        int rows = matrix.length;
	        int cols = matrix[0].length;

	        int[][] transpose = new int[cols][rows];  // Note the swapped dimensions

	        // Compute transpose
	        for (int i = 0; i < rows; i++) {
	            for (int j = 0; j < cols; j++) {
	                transpose[j][i] = matrix[i][j];
	            }
	        }

	        // Display original matrix
	        System.out.println("Original Matrix:");
	        for (int[] row : matrix) {
	            for (int num : row) {
	                System.out.print(num + " ");
	            }
	            System.out.println();
	        }

	        // Display transposed matrix
	        System.out.println("Transposed Matrix:");
	        for (int[] row : transpose) {
	            for (int num : row) {
	                System.out.print(num + " ");
	            }
	            System.out.println();
	        }
	    
	}

}
