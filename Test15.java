package javaprograms;
import java.util.Scanner;
public class Test15 {
	

	
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        int[] arr = new int[10];

	        System.out.println("Enter 10 elements for the 1D array:");
	        for (int i = 0; i < 10; i++) {
	            arr[i] = sc.nextInt();
	        }

	        System.out.println("You entered:");
	        for (int i = 0; i < 10; i++) {
	            System.out.print(arr[i] + " ");
	        }

	        sc.close();
	    }
	}


