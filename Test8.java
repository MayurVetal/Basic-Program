package javaprograms;

public class Test8 {
	public class LongRangeCheck {
	    public static void main(String[] args) {
	        long minLong = Long.MIN_VALUE;
	        long maxLong = Long.MAX_VALUE;

	        System.out.println("Within the range of long:");
	        System.out.println("Minimum long: " + minLong);
	        System.out.println("Maximum long: " + maxLong);

	        // Using BigInteger to go beyond long range
	        BigInteger belowMin = BigInteger valueOf(minLong) subtract(BigInteger ONE);
	        BigInteger aboveMax = BigInteger valueOf(maxLong) add(BigInteger.ONE);

	        System.out.println("\nOutside the range of long:");
	        System.out.println("One less than Long.MIN_VALUE: " + belowMin);
	        System.out.println("One more than Long.MAX_VALUE: " + aboveMax);
	    }
	}

}
