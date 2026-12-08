// lines 4 - 29 is coding from a template the pearson plus online book provided
// I added the corresponding constructor and methods that the given code referred to

import java.util.Scanner;

public class Exercise10_03 {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		System.out.print("Enter an integer: ");
		MyInteger n1 = new MyInteger(input.nextInt());
		System.out.println("n1 is even? " + n1.isEven());
		System.out.println("n1 is prime? " + n1.isPrime());
		System.out.println("15 is prime? " + MyInteger.isPrime(15));

		char[] chars = {'3', '5', '3', '9'};
		System.out.println(MyInteger.parseInt(chars));

		System.out.print("Enter a string: ");
		String s = input.next();
		System.out.println("You entered " + MyInteger.parseInt(s));

		System.out.print("Enter an integer: ");
		MyInteger n2 = new MyInteger(input.nextInt());
		System.out.println("n2 is odd? " + n2.isOdd());
		System.out.println("45 is odd? " + MyInteger.isOdd(45));
		System.out.println("n1 is equal to n2? " + n1.equals(n2));
		System.out.println("n1 is equal to 5? " + n1.equals(5));
	}
}

// Creation of integer class
class MyInteger
{
    // private data field for an int value
	private int value;


    // constructor with an int perameter that equates it to the value data field
	public MyInteger (int number) {

		value = number;
	}

    // getter method that returns value in int variable value
	public int getValue() {
		return value;
	}

    // method that returns true if value is an even number
	public boolean isEven() {
		return value % 2 == 0;
	}

    // static method that returns true if value is an even number
	public static boolean isEven(int number) {
		return number % 2 == 0;
	}

    // method that returns true if value is an odd number
	public boolean isOdd() {
		return value % 2 != 0;
	}

    // static method that returns true if value is an odd number 
	public static boolean isOdd(int number) {
		return number % 2 != 0;
	}

    // method that checks if value entered less than 2 or divisible by anything other than 1 and itself. 
    // if value is less than 2 and is divisible by number in loop, false is returned. otherwise true is returned. 
	public boolean isPrime()
	{

		if (value < 2)
		{
			return false;
		}

		for (int i = 2; i < value; i++)
		{
			if (value % i == 0 )
			{
				return false;
			}


		}

		return true;
	}
	
	// static method that checks if value entered less than 2 or divisible by anything other than 1 and itself. 
	public static boolean isPrime(int number)
	{

		if (number < 2)
		{
			return false;
		}

		for (int i = 2; i < number; i++)
		{
			if (number % i == 0 )
			{
				return false;
			}


		}

		return true;
	}
	
    // static method that uses MyInteger class parameter and getValue() method to check if value is even
	public static boolean isEven(MyInteger number) {
		return number.getValue() % 2 == 0;

	}
    
    // static method that uses MyInteger class parameter and getValue() method to check if value is odd
	public static boolean isOdd(MyInteger number) {
		return number.getValue() % 2 != 0;

	}

    // static method that checks if value entered less than 2 or divisible by anything other than 1 and itself. 
    // uses MyInteger class parameter and getValue() method 
	public static boolean isPrime(MyInteger number) {

		if (number.getValue() < 2)
		{
			return false;
		}

		for (int i = 2; i < number.getValue(); i++)
		{
			if (number.getValue() % i == 0 )
			{
				return false;
			}


		}

		return true;

	}

    // method with a boolean return that checks if a number entered in the parameter of the method is equal to value of the value variable
	public boolean equals(int number) {

		return number == value;

	}

    // method with a boolean return that checks if MyInteger class number parameter is equal to value of the value variable
	public boolean equals(MyInteger number) {

		return number.getValue() == value;
	}

    // method that takes characters in an array, converts them to a string, and then converts that string into integers
	public static int parseInt(char[] digits) {
	    
	    String str = new String(digits);
	    
	    int result = Integer.parseInt(str);
	    
	    return result;



	}

    // method that converts a string to an integer
	public static int parseInt(String str) {
	    
	    int result = Integer.parseInt(str);
	    
	    return result;



	}
}


