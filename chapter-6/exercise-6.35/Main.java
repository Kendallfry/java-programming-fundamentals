// This program is used to compute the area of a pentagon
// A side in input and the program


import java.util.Scanner;

public class Main
{
	public static void main(String[] args) {

        // Scanner input
		Scanner input = new Scanner(System.in);
		System.out.println("Enter a side: ");

        // input for side varibale
		double side = input.nextDouble();

        // calls area method
		double area = area (side);

		System.out.println(area);

	}

    // area method
	public static double area(double side) {

		double areaNum = 0;
		// formula for finding area
		double area = (5 * Math.pow(side,2)) / (4 * Math.tan(Math.PI/5));

		areaNum+=area;

		return areaNum;
	}


}

