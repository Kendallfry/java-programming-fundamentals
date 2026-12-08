import java.util.Scanner;


public class Main
{
	public static void main(String[] args) {
        // Scanner Input
		Scanner input = new Scanner(System.in);

        // Input that displays as string
		System.out.println("Enter the first 12 digits of an ISBN-13 ");
		String isbn = input.nextLine();
        // ensures 12 digits are input
		while (isbn.length() != 12) {
			System.out.println("Please enter 12 digits");
			isbn = input.nextLine();
		}
        
        // defines sum to be used for 13th character calculation
		int sum = 0;

        // for loop that counts through and validates each line digit in idbn
		for (int i = 0; i < 12; i++) {
		    
		    // creates variable that will capture value at each point of isbn (0-11)
		    char num = isbn.charAt(i);

            // if statment that will end program and promt user to rerun if any characters outside of 0-9 are used for isbn
			if (num < '0' || num > '9') {
				System.out.println("Invalid Input. Only 12 numbers are allowed. Please run the program again.");
				return;
			}
			
			// creates variable that extracts portion of isbn 
			String digit = isbn.substring(i, i + 1);
			
			// converts extracted portion of isbn and turns into an integer
            int number = Integer.parseInt(digit);

            // adds digits to sum, multiplying every second digit by 3
			if (i % 2 == 0) {
				sum+= number;
			}

			else {
				sum+= number * 3;
			}
		}
		
		// calculated 13th digit using checksum formula
		int sumcheck = 10 - (sum % 10);

        // makes last digit 0 if sumcheck = 10
		if (sumcheck == 10) {
			sumcheck = 0;



		}

		System.out.println("The ISBN-13 number is " + isbn + sumcheck);
	}
}

