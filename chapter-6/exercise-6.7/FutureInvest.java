import java.util.Scanner;

public class FutureInvest
{
	public static void main(String[] args) {

		//scanner input
		Scanner input = new Scanner(System.in);

		// input for investment amount
		System.out.println("Enter the investment amount: ");
		double investmentAmount = input.nextDouble();

		// input for annual interest rate
		System.out.println("Enter the Annual Interest Rate: ");
		double monthlyInterestRate = input.nextDouble()/1200;

		// number of years invested
		int years = 30;
		
        // displays for investment amount and interest rate
		System.out.printf("%s %.2f%n", "The amount invested:" , investmentAmount);
		System.out.println("Annual interest rate: " + monthlyInterestRate * 1200);

		// print startement for headings after results are displayed
		System.out.printf("%s    %15s%n","Years", "Future Value");


		// calling of final investment amount which is equated to future investment amount method
		double finalInvestmentAmount = futureInvestmentValue(investmentAmount, monthlyInterestRate,years);


	}

	// future investment amount method
	// method takes on 3 parameters used to calculate annual intesrest rate
	public static double futureInvestmentValue(
	    double investmentAmount, double monthlyInterestRate, int years) {

		// creates variable for final investment amount
		double finalInvestmentAmount = investmentAmount;

		// counter for method
		int i = 0;

		//counter which will represent years displayed
		int j = 1;

		// while loop that will iterate method for each year of investment
		while (i < years) {

			// formula pulled from exersice 2.21 for calculating montly interest (this will be annaul interest)
			finalInvestmentAmount = investmentAmount * (Math.pow((1 + monthlyInterestRate ), 12 ));

			// updates value of investment amount to be used for next iteration
			investmentAmount = finalInvestmentAmount;

			// prints final yearly amount after annual interest compounding
			System.out.printf("%d    %15.2f%n", j, finalInvestmentAmount);

			// counters for method and year number display
			i++;
			j++;
		}

		// returns finalInvestmentAmount to method in main
		return finalInvestmentAmount;

	}
}


