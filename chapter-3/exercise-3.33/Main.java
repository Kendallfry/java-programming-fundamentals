import java.util.Scanner;

	public class Main {
		public static void main(String[] args) {
			// Create a Scanner
			Scanner input = new Scanner(System.in);

			// Input 1st package weight and price
			System.out.print(
			    "Enter weight and price for package 1: ");
			double weight1 = input.nextDouble();
			double price1 = input.nextDouble();
			
			// Input 2nd package weight and price
			System.out.print(
			    "Enter weight and price for package 2: ");
			double weight2 = input.nextDouble();
			double price2 = input.nextDouble();
			
			// calculates which combos have a better price ratio.
			double packageTotal1 = price1 / weight1;
			double packageTotal2 = price2 / weight2;
			
			
			// if/else series that compares prices of the packages
			if (packageTotal1 < packageTotal2)
			{
			    System.out.print("Package 1 has a better price.");
		
			}
			
			else if (packageTotal2 < packageTotal1)
			{
			    System.out.print("Package 2 has a better price.");
			}
			
			else
			{
			    System.out.print("The packages have the same price.");
			}
		}
	    
	}
