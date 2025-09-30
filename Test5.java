package javaprograms;

public class Test5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stubpublic class RangeExample {
	    
	        // int range: -2147483648 to 2147483647

	        // Numbers within the int range
	        int withinInt = 100;

	        // Numbers outside the int range
	        long belowIntMin = (long) Integer.MIN_VALUE - 1;
	        long aboveIntMax = (long) Integer.MAX_VALUE + 1;

	        // Print numbers within the range of int
	        System.out.println("Number within int range: " + withinInt);

	        // Print numbers outside the range of int
	        System.out.println("Number just below int MIN value: " + belowIntMin);
	        System.out.println("Number just above int MAX value: " + aboveIntMax);
	    }
	

	

}
