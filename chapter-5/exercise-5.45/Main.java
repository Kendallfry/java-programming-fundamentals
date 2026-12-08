import java.util.Scanner;

public class Main {
	public static void main(String[] args)
	{

		// Scanner for user input
		Scanner input = new Scanner(System.in);

		// stores the total of 10 numbers
		double sum = 0;

		// store the sum of each of 10 numbers squared
		double sumOfSquares = 0;

		// sets the amount of numbers to be entered
		int count = 10;

		System.out.println("Enter 10 numbers: ");

		// for loop that allows user to enter 10 munbers
		for (int i = 0; i < count; i++) {
			double number = input.nextDouble();

			// calculated and stores the sum of numbers input on each iteration
			sum += number;

			// calculated and stores the sum of each number squared
			sumOfSquares += number * number;
		}

		// calculates mean
		double mean = sum/count;

		// calculates standard deviation
		double deviation = Math.pow((sumOfSquares - (sum * sum) / count) / (count - 1), .5);
		System.out.printf("The mean is %.2f%n", mean);
		System.out.printf("The standard deviation is %.5f%n", deviation);
	}

}
