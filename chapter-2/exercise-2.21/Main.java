import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		// Create a Scanner
		Scanner input = new Scanner(System.in);

		// Investment amount input
		System.out.print(
		    "Enter Investment Amount: ");
		double investmentAmount = input.nextDouble();


		// Monthly interest rate input
		System.out.print(
		    "Enter Monthly Interest Rate: ");
		double interestRate = input.nextDouble()/1200;
		
		
		// Years invested input
		System.out.print(
		    "Enter number of years you will be invested: ");
		double years = input.nextDouble();
		
		// Future Investment Amount
		double futureInvestmentAmount = investmentAmount * (Math.pow((1 + interestRate ), years * 12));

	
		System.out.print(
		    "Your Future Investment Amount is: " + futureInvestmentAmount + "." );
		
	}
}


