package javaprograms;

public class Test6 {
	public class LongRangeCheck {
	    public static void main(String[] args) {
	        
	        long minLong = Long.MIN_VALUE;
	        long maxLong = Long.MAX_VALUE;

	        System.out.println("Within the range of long:");
	        System.out.println("Minimum long: " + minLong);
	        System.out.println("Maximum long: " + maxLong);

	        System.out.println("\nOutside the range of long (using BigInteger):");

	        // Use BigInteger for values beyond long
	        java.math.BigInteger beyondMin = java.math.BigInteger.valueOf(minLong).subtract(java.math.BigInteger.ONE);
	        java.math.BigInteger beyondMax = java.math.BigInteger.valueOf(maxLong).add(java.math.BigInteger.ONE);

	        System.out.println("One less than Long.MIN_VALUE: " + beyondMin);
	        System.out.println("One more than Long.MAX_VALUE: " + beyondMax);
	    }
	}

}
