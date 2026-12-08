import java.util.Scanner;

public class Main
{
	public static void main(String[] args) {

		// Scanner input
		Scanner input = new Scanner(System.in);

		// array that stores number of times 1-100 occur
		int[] counts = new int[101];

		System.out.println("Enter intergers between 1 and 100");

		// variable for number user will input
		int number = input.nextInt();

		// while loop that takes numbers until 0 is entered
		while (number !=0) {

			// this iteration increases a number's occurences by one each time the number is entered
			counts[number]++;
			// allows next number to be input
			number = input.nextInt();

		}

		// for loop that check the occurence of each number input
		for (int i = 1; i <= 100; i++) {

			// checks if number of occurences is more than 0
			if (counts[i] > 0) {

				// if number of occurences is one, this concatenation prints
				if (counts[i] == 1) {
					System.out.println(i + " occurs 1 time");
				}

				// if number of occurences is more than one, this concatenation prints

				else {
					System.out.println(i + " occurs " + counts[i] + " times");
				}
			}
		}
	}
}

