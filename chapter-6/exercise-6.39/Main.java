//this project take inputs for 3 different points on a line and checks the position of the last point entered
//in relation to the 1st and 2nd point.

import java.util.Scanner;

public class Main
{
	public static void main(String[] args) {

        // Scanner input
		Scanner input = new Scanner(System.in);

        // inputs for all points on the line
		System.out.println("Enter value for x0");
		double x0 = input.nextDouble();

		System.out.println("Enter value for y0");
		double y0 = input.nextDouble();

		System.out.println("Enter value for x1");
		double x1 = input.nextDouble();

		System.out.println("Enter value for y1");
		double y1 = input.nextDouble();

		System.out.println("Enter value for x2");
		double x2 = input.nextDouble();

		System.out.println("Enter value for y2");
		double y2 = input.nextDouble();


        // if/else statment that calls different methods, 2 of  which use a formula from Exercise 3.32 to determine the posistion of the last point
        // input above, in relation to the 1st 2 inputs
        // booleans are used to dertermine which line will print
        
		if (leftOfTheLine(x0, y0, x1, y1, x2, y2)) {
			System.out.println("(" + x2 + ", " + y2 + ") is on the left side of the line from (" + x0 + ", " + y0 + ") to (" + x1 + ", " + y1 + ")");
		}

		else if (onTheLineSegment(x0, y0, x1, y1, x2, y2)) {

			System.out.println("(" + x2 + ", " + y2 + ") is on the line segment from (" + x0 + ", " + y0 + ") to (" + x1 + ", " + y1 + ")");


		}
		else if (onTheSameLine(x0, y0, x1, y1, x2, y2)) {

			System.out.println("(" + x2 + ", " + y2 + ") is on the same line from (" + x0 + ", " + y0 + ") to (" + x1 + ", " + y1 + ")");

		}



		else {
			System.out.println("(" + x2 + ", " + y2 + ") is on the right side of the line from (" + x0 + ", " + y0 + ") to (" + x1 + ", " + y1 + ")");
		}

	}

    // method that determines if the last point is to the left of the line based on formula from exersice 3.32
	public static boolean leftOfTheLine(double x0, double y0,double x1, double y1,double x2, double y2) {

		double location = (x1-x0)*(y2-y0)-(x2-x0)*(y1-y0);

		return location > 0;

	}

    // method that determines if the last point on the same line based on formula from exersice 3.32

	public static boolean onTheSameLine(double x0, double y0,double x1, double y1,double x2, double y2) {

		double location = (x1-x0)*(y2-y0)-(x2-x0)*(y1-y0);

		return location == 0;

	}


    // conditionals are used here to check whether last point is on the line and in between 1st 2 points 
    // checks last point numbers against 1st 2 points when they are reversed as well
	public static boolean onTheLineSegment(double x0, double y0,double x1, double y1,double x2, double y2) {

		boolean sameLine = onTheSameLine(x0, y0, x1, y1, x2, y2);

		boolean xBetween = (x2 >= x0 && x2 <= x1) ||
		                   (x2 >= x1 && x2 <= x0);

		boolean yBetween = (y2 >= y0 && y2 <= y1) ||
		                   (y2 >= y1 && y2 <= y0);

		return sameLine && xBetween && yBetween;

	}
}

