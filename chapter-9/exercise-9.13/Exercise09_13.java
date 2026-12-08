import java.util.Scanner;

public class Exercise09_13 {
	public static void main(String[] args) {


		// scanner input
		Scanner input = new Scanner(System.in);


		// gets number of rows and columns
		System.out.print("Enter the number of rows and columns of the array: ");

		int rows = input.nextInt();
		int columns = input.nextInt();


		// create two dimensional array that will take rows and colums input
		double [][] numbers = new double [rows][columns];

		System.out.println("Enter the array:");

		// loops thorugh rows and colums to fill array
		for (int i = 0; i < rows; i++) {

			for (int j = 0; j < columns; j++) {

				numbers [i][j] = input.nextDouble();
			}


		}

		// calls method to find largets element
		Location largest = locateLargest(numbers);

		// Prints largest value and its location
		System.out.println("The largest element is " +  largest.maxValue + ", located at (" + largest.row + ", " + largest.column + ")");
	}

	// method that finds largest value in a 2 dimensional array
	public static Location locateLargest(double[][] a) {

		// Creates Location object
		Location location = new Location();

		// Sets initial largest value and location
		location.maxValue = a[0][0];
		location.row = 0;
		location.column = 0;

		// Searches through each row and column
		for (int i = 0; i < a.length; i++) {

			for (int j = 0; j < a[i].length; j++) {

				// Updates location if a larger value is found
				if (a[i][j] > location.maxValue) {

					location.maxValue = a[i][j];
					location.row = i;
					location.column = j;
				}
			}
		}

		// returns location
		return location;
	}
}

// this class stores largest value and its position
class Location {

	public int row;

	public int column;

	public double maxValue;
}
