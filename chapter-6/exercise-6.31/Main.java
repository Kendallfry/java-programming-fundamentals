//This program allows a user to input a credit card number that must be between 14-16 digits.
// The number must also start with either a 4, 5, 6, or 37.
// Once the numbers are input, each numbers value is taken and put through a validating formula which checks if the
// entered numbers are appropriate for a credit card number according to Luhn Check


import java.util.Scanner;

public class Main
{
	public static void main(String[] args) {


		// Scanner input
		Scanner input = new Scanner(System.in);

		// long input for credit card number
		System.out.println("Enter a credit card number as a long integer: ");
		long cardNum = input.nextLong();



		// used String.valueOf() method as long cannot be used directly with the .length() method.
		// this if block ensures that the number of the card is between 13 -16 digits
		// the block also ensures that the card number begins with either 4,5,6 or 37.
		// in the event the if statment becomes true, the program will print that the number is invalid and the program will end
		if ((String.valueOf(cardNum).length() < 13 || String.valueOf(cardNum).length() > 16)

		        ||

		        (String.valueOf(cardNum).charAt(0) < '4' || String.valueOf(cardNum).charAt(0) > '6')

		        &&

		        (String.valueOf(cardNum).charAt(0) != '3' || String.valueOf(cardNum).charAt(1) != '7')
		   )

		{
			System.out.println("Invalid");
			return;

		}


		// takes the 2nd number for each number in the credit card and doubles it in a method according to Luhns check
		int digit1 = sumOfDoubleEvenPlace(cardNum);


		// take each number not taken for digit1 and adds them together in a method
		int digit2 = sumOfOddPlace(cardNum);



		// prints whether card number entered is valid or invalid accoriding to Luhns check
		if (isValid(cardNum)) {
			System.out.println(cardNum + " is valid");
		}

		else {
			System.out.println (cardNum + " is invalid");
		}


	}

	// used for 1st collection of numbers in card validation
	// checks if number is single digit, if so, it adds the number to digit1
	// if the number is doulbe digits ("12, "13", etc.) num1 and num2 seperates the numbers and then adds them together
	// so that number is 1 digit. That number is then returned and added to digit1


	// Returns the doulbe of each value of every second number of card number
	// Returns the sum of the 1st and 2nd digit of a doulbe digit number from sumOfDoubleEvenPlace method
	public static int getDigit(int number) {
		if (number <10) {
			return number;
		}


		int num1 = number / 10;
		int num2 = number % 10;
		number = num1 + num2;
		return number;


	}


	// takes every second number and doulbes it with getDigit methood. Adds each number to digit1 through each loop

	public static int sumOfDoubleEvenPlace(long number) {
		int digit1 = 0;
		int i;


		// if block takes every second number if the card number entered is an even number
		// this ensures Luhns pattern is followed
		if (String.valueOf(number).length() % 2 == 0) {
			// counting i with 1st then every 2nd digit
			for (i = 0; i < String.valueOf(number).length(); i+=2) {
				// System.out.println("i  " + String.valueOf(number).charAt(i));
				// creates a variale that will be used to capture all number 2nd from the right of the card number
				// to be used in formula for 1st set of numbers in card validation
				// the subtraction of '0' subtracts the unicode value and leaves only the value in the position
				int num = String.valueOf(number).charAt(i) - '0';
				digit1+=getDigit(num * 2);



			}
		}


		else {
			// using i to count with 2nd then every other digit for odd length card numbers
			for (i = 1; i < String.valueOf(number).length(); i+=2) {
				// System.out.println("i  " + String.valueOf(number).charAt(i));
				// creates a variale that will be used to capture all number 2nd from the right of the card number
				// to be used in formula for 1st set of numbers in card validation
				int num = String.valueOf(number).charAt(i) - '0';
				digit1+=getDigit(num * 2);



			}
		}



		return digit1;

	}


	// takes the value of each number left after sumOfDoubleEvenPlace() numbers and adds them to digit2
	public static int sumOfOddPlace(long number)
	{

		int j;
		int digit2 = 0;

		if (String.valueOf(number).length() % 2 == 0)
		{

			for (j = 1; j < String.valueOf(number).length(); j+=2)
			{
				// creates a variale that will be used to capture all numbers 2nd from the right of the card number
				// to be used in formula for 1st set of numbers in card validation
				int num2 = String.valueOf(number).charAt(j) - '0';
				// System.out.println("j  "  + String.valueOf(number).charAt(j));
				digit2+=num2 ;

			}
		}

		else {

			for (j = 0; j < String.valueOf(number).length(); j+=2)
			{
				// creates a variale that will be used to capture all number 2nd from the right of the card number
				// to be used in formula for 1st set of numbers in card validation
				int num2 = String.valueOf(number).charAt(j) - '0';
				// System.out.println("j  "  + String.valueOf(number).charAt(j));
				digit2+=num2 ;



			}

		}

		return digit2;

	}



	// checks whether digit1 and digit2 are divisible by 10. If so true is returned to main() to print that card is valid
	// If not, returns false so that an invalid print statment is shown on the console.
	public static boolean isValid(long number) {
		int digit1 = sumOfDoubleEvenPlace(number);
		int digit2 = sumOfOddPlace(number);

		int total = digit1 + digit2;

		if (total % 10 == 0) {
			return true;
		}

		else {
			return false;
		}



	}
}


