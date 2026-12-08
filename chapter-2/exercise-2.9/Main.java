import java.util.Scanner;

	public class Main {
		public static void main(String[] args) {
			// Create a Scanner
			Scanner input = new Scanner(System.in);

			// Input Starting Velocity
			System.out.print(
			    "Enter Starting Velocity: ");
			double velocityStart = input.nextDouble();
			// Input Ending Velocity
			System.out.print(
			    "Enter Ending Velocity: ");
			double velocityEnd = input.nextDouble();
			// Input Time
			System.out.print(
			    "Enter time: ");
			double time = input.nextDouble();

			double acceleration = (velocityStart - velocityEnd) / time;
			
			System.out.println ("The average acceleratiom is " + acceleration + ".");
		
		}
	}
	

