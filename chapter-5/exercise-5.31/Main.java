import java.util.Scanner;

public class Main
{
	public static void main(String[] args) {
	
	// Scanner Created
	Scanner input = new Scanner (System.in);
	
	
	// input for loan amount
	System.out.println("Enter the investment amount:");
	double loan = input.nextDouble();
	
	
	// input for interest rate
	System.out.println("Enter the interest rate");
	double rate = input.nextDouble();
	
	
	// input for amount og months invested
	System.out.println("Enter the amount of months you wil be invested");
	int term = input.nextInt();
	
	// "count" variable initialized to control while loop
	int count = 1;
	
	
	System.out.println( "Month" + "        " +  " Total Pay");
	while (count<= term)
	{
	    double cdValue = loan + loan * rate / 1200;
	    loan = cdValue;
	    System.out.printf("%s %20.2f%n", count, cdValue);
	    count++;
	}
	
	
	}
}

