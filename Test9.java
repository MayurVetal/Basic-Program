package javaprograms;

public class Test9 {
	    public static void main(String[] args) {
	        // Double range
	        double minDouble = -Double.MAX_VALUE;
	        double maxDouble = Double.MAX_VALUE;

	        System.out.println("Within the range of double:");
	        System.out.println("Minimum double (most negative): " + minDouble);
	        System.out.println("Maximum double: " + maxDouble);

	        System.out.println("\nOutside the range of double:");

	        // Use scientific notation to go beyond double range
	        double beyondMax = maxDouble * 10;
	        double beyondMin = minDouble * 10;

	        System.out.println("One more than Double.MAX_VALUE: " + beyondMax);
	        System.out.println("One less than -Double.MAX_VALUE: " + beyondMin);
	    }
	}

 
