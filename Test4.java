package javaprograms;

public class Test4 {

	public static void main(String[] args) {
		
	        float withinRangeMin = -3.4E+38f;
	        float withinRangeMax = 3.4E+38f;

	        // Numbers outside the float range
	        double belowFloatMin = -3.4E+39;  // Below the minimum float value
	        double aboveFloatMax = 3.4E+39;   // Above the maximum float value

	        System.out.println("Number within float range (min): " + withinRangeMin);
	        System.out.println("Number within float range (max): " + withinRangeMax);
	        System.out.println("Number just below float MIN value: " + belowFloatMin);
	        System.out.println("Number just above float MAX value: " + aboveFloatMax);
	    }
	}

	


