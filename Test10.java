package javaprograms;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.Scanner;
public class Test10 {
	
	

	    public static void main(String[] args) throws IOException {

	        // === Using BufferedReader ===
	        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	        System.out.println("Using BufferedReader:");
	        System.out.print("Enter your name: ");
	        String nameBr = br.readLine();

	        System.out.print("Enter your age: ");
	        int ageBr = Integer.parseInt(br.readLine());

	        System.out.println("Hello " + nameBr + ", you are " + ageBr + " years old.\n");

	        // === Using Scanner ===
	        Scanner sc = new Scanner(System.in);
	        System.out.println("Using Scanner:");
	        System.out.print("Enter your name: ");
	        String nameSc = sc.nextLine();

	        System.out.print("Enter your age: ");
	        int ageSc = sc.nextInt();

	        System.out.println("Hello " + nameSc + ", you are " + ageSc + " years old.");

	        sc.close();
	    
	}

}
