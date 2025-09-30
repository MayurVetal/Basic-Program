package javaprograms;

public class Test7 {
	public class ShortRangeCheck {
	    public static void main(String[] args) {
	        short minShort = Short.MIN_VALUE;
	        short maxShort = Short.MAX_VALUE;

	        System.out.println("Within the range of short:");
	        System.out.println("Minimum short: " + minShort);
	        System.out.println("Maximum short: " + maxShort);

	        // Using int to go beyond short range
	        int belowMin = minShort - 1;
	        int aboveMax = maxShort + 1;

	        System.out.println("\nOutside the range of short:");
	        System.out.println("One less than Short.MIN_VALUE: " + belowMin);
	        System.out.println("One more than Short.MAX_VALUE: " + aboveMax);
	    }
	}


}
