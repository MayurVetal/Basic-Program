package javaprograms;
import java.util.Scanner;


public class Test11 {
	

	
	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);

	        System.out.print("How many numbers do you want to average? ");
	        int count = scanner.nextInt();

	        double sum = 0;

	        for (int i = 1; i <= count; i++) {
	            System.out.print("Enter number " + i + ": ");
	            double num = scanner.nextDouble();
	            sum += num;
	        }

	        double average = sum / count;

	        System.out.println("The average is: " + average);

	        scanner.close();
	    }
}
	    
	
	

