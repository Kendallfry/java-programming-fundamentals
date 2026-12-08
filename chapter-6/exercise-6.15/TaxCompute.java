public class TaxCompute
{
	public static void main(String[] args) {
	    
	    // prints headers for columns 
		System.out.printf("%-15s %-15s %-15s %-15s %-17s%n", "Taxable Income","Single","Married Joint","Married Seperate","Head of House");

        // defines taxable income
		double taxableIncome = 50000;

        // while loop that calls computeTax method for each series of filers.
        // prints all incomes and taxes based on filing atatus
        // adds 50 to taxableIncome until it reaches 60,000
		while (taxableIncome <= 60000)
		{
		    double singleFile = Math.round(computeTax(0, taxableIncome));
		    double marriedFile = Math.round(computeTax(1, taxableIncome));
		    double marriedSepFile = Math.round(computeTax(2, taxableIncome));
		    double headOfHouseFile = Math.round(computeTax(3, taxableIncome));
			System.out.printf("%-15.0f %-15.0f %-15.0f %-15.0f %-17.0f%n",taxableIncome, singleFile, marriedFile, marriedSepFile, headOfHouseFile);
			taxableIncome+=50;
		}
	}

    // method that uses tax percentages from chapter 3. 
    // which will be called in the main and computed for each iteration of taxableIncome increase
	public static double computeTax(int status, double taxableIncome)
	{
		double tax = 0;

		// single filer
		if(status == 0)
		{

			tax = 8350 * 0.10 + (33950 - 8350) * 0.15 +
			      (taxableIncome - 33950) * 0.25;
		}

		// Married filed jointly
		else if(status == 1)
		{
			tax = 16700 * 0.10 + (taxableIncome - 16700) * 0.15;

		}

		// Married filed seperatley
		else if(status == 2)
		{
			tax = 8350 * 0.10 + (33950 - 8350) * 0.15 +
			      (taxableIncome - 33950) * 0.25;
		}


		// Head of house
		else if(status == 3)
		{
			tax = 11950 * 0.10 + (45500 - 11950) * 0.15 +
			      (taxableIncome - 45500) * 0.25;
		}

		return tax;
	}
}

