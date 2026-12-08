public class FeetToMeters
{
	public static void main(String[] args) {
	    // print statemnt for heading of columns
		System.out.printf("%-10s %-15s %-15s %s%n","Feet", "Meters", "Meters", "Feet");
		
		// predefines foot for later use in method
		double foot = 1;
		
		//predefines meter for later use in method
		double meter = 20;
		
		// declares varible to be used for meters in footToMeter method
		double meters;
		
		// declares varible to be used for feet in meterToFoot method
		double feet;

        // counter defind for while loop iteration
		int i = 1;
		
		// while loop that will run and print methods 10 times
		while (i<=10)
		{

			meters = footToMeter(foot);
			feet = meterToFoot(meter);

			System.out.printf("%.1f    %15.3f %15.1f %15.4f%n", foot, meters,meter,feet);

			foot++;
			meter+=5;
			i++;
		}

	}

	// Method for feet to meters
	public static double footToMeter(double foot) {

		double meter = .305 * foot;
		return meter;

	}

	// convert from meters to feet
	public static double meterToFoot(double meter) {

		double foot = 3.279 * meter;
		return foot;


	}
}


