import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		// Create a Scanner
		Scanner input = new Scanner(System.in);

		// Input for a
		System.out.print(
		    "Enter value for a: ");
		double a = input.nextDouble();


		// Input for b
		System.out.print(
		    "Enter value for b: ");
		double b = input.nextDouble();


		// Input for c
		System.out.print(
		    "Enter value for c: ");
		double c = input.nextDouble();
		
		
        // formula for calculating discriminant
		double discriminant = Math.pow(b,2) - (4 * a * c);

		// Formula for r1
		double r1= (-b + Math.pow(discriminant, 0.5)) / (2 * a);

		// Formula for r2
		double r2= (-b - Math.pow(discriminant, 0.5)) / (2 * a);
		
		
        // if/else series that checks value of discriminant
		if (discriminant >= 1)
		{
			System.out.println("The equation has two roots " + r1 + " and " + r2 + ".");
		}

		else if (discriminant == 0)
		{
			System.out.println("The equation has one root of " + r1 + ".");
		}

		else
		{
			System.out.println("The equation has no real roots.");
		}

	}
}


