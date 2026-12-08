import java.util.Scanner;

	public class Main {
		public static void main(String[] args) {
			// Create a Scanner
			Scanner input = new Scanner(System.in);

			// x1 input
			System.out.print(
			    "Enter x1 value: ");
			double x1 = input.nextDouble();
			// y1 input
			System.out.print(
			    "Enter y1 value: ");
			double y1 = input.nextDouble();
			// x2 input
			System.out.print(
			    "Enter x2 value: ");
			double x2 = input.nextDouble();
			// y 2 input
			System.out.print(
			    "Enter x2 value: ");
			double y2 = input.nextDouble();

			double distance= Math.pow(Math.pow((x2-x1), 2) + Math.pow((y2-y1), 2), 0.5);
			
			System.out.println ("The distance of the two points is " + distance + ".");
		
		}
	}
	

