import java.util.Scanner;

public class Main {

	public static void main (String[] args) {

		// Create a scanner

		Scanner input = new Scanner(System.in);

		// loan amount input that doesnt allow negative numbers to be entered
		System.out.println(
		    "Enter the loan amount:");
		double loan = input.nextDouble();

		while (loan <= 0) {
			System.out.println("Please enter a number with a value above 0");
			loan = input.nextDouble();
		}

		// loan term length input that doesnt allow negative numbers to be entered
		System.out.println(
		    "Enter the number of years to pay off the loan");
		double term = input.nextDouble();

		while (term <= 0) {
			System.out.println("Please enter a number with a value above 0");
			term = input.nextDouble();
		}

		// initial interest rate and headings printed to the console
		double rate = 5.0;
		System.out.printf("%s %15s %15s%n","Interest Rate","Montly Pay","Total Pay");

		// while statement that initializes monthlyInterestRate, monthlyPay, and formulas. A common monthly pay formula is used to accomplish this.
		while (rate <= 8.0) {


			double monthlyInterestRate = rate/1200;
			// formula for calculating monthly interest >>> P = r(1+r)^n/(1+r)^n-1
			double monthlyPay = loan * (monthlyInterestRate * (Math.pow((1 + monthlyInterestRate),(term * 12))) / (Math.pow((1+monthlyInterestRate),(term * 12)) - 1));
			double totalPay = monthlyPay * term * 12;


			System.out.printf(" %.3f%% %17.2f %18.2f%n", rate, monthlyPay,totalPay);
			
			// rate is increased at each look until the rate reaches 8.
			rate = rate + 1.0/8;
		}

	}
}

