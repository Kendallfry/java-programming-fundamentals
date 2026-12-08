import java.util.Scanner;

public class Exercise09_11
{
	public static void main(String[] args) {

		// scanner input
		Scanner input = new Scanner(System.in);

		// input for 6 numbers
		System.out.print("Enter a,b,c,d,e,f: ");

		double a = input.nextDouble();
		double b = input.nextDouble();
		double c = input.nextDouble();
		double d = input.nextDouble();
		double e = input.nextDouble();
		double f = input.nextDouble();

		// creates equation
		LinearEquation equation1 = new LinearEquation(a, b, c, d, e, f);

		// Checks if the equation has a solution
		if (equation1.isSolvable()) {

			System.out.println("x is " + equation1.getX() + " and y is " + equation1.getY());

		} else {

			System.out.println("The equation has no solution.");
		}
	}
}

// class for LinearEquation and its data fields 
class LinearEquation {

	private double a;
	private double b;
	private double c;
	private double d;
	private double e;
	private double f;

    // constructor that assigns values to be used when LinearEquation is invoked
	LinearEquation (double a1, double b1, double c1, double d1, double e1, double f1) {

		a = a1;
		b = b1;
		c = c1;
		d = d1;
		e = e1;
		f = f1;
	}

	// Returns a
	public double getA() {
		return a;
	}

	// Returns b
	public double getB() {
		return b;
	}
	// Returns c
	public double getC() {
		return c;
	}
	// Returns d
	public double getD() {
		return d;
	}
	// Returns e
	public double getE() {
		return e;
	}
	// Returns f
	public double getF() {
		return f;
	}

    // check to ensure denominator isnt 0, as 0 would make euqation not solvable
	public boolean isSolvable() {
		return (a * d - b * c) != 0;
	}

    // method uses formula to calculate and retrun value of X
	public double getX() {
		return (e * d - b * f) / (a * d - b * c);
	}
	
	// method uses formula to calculate and retrun value of y
	public double getY() {
		return (a * f - e * c) / (a * d - b * c);
	}

}

