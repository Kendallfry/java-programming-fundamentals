import java.util.Scanner;

public class Main {
	public static void main(String[] args)
	{

		// Scanner for user input
		Scanner input = new Scanner(System.in);
		
		
        // array used for 10 numbers inpur for deviation formula
		double [] numbers = new double [10];

		System.out.println("Enter 10 numbers: ");

		// for loop that allows user to enter 10 munbers
		for (int i = 0; i < numbers.length; i++) {
			numbers [i] = input.nextDouble();
		}
		
		
		// calls mean method whcih will calculat mean of 10 entered numbers
		double average = mean(numbers);
			
		// calls deviation method which will calculate standard deviation of 10 numbers 
		double standardDeviation = deviation(numbers);

        // prints out average of numbers after mean method is exectued 
		System.out.printf("The mean is %.2f%n", average);
		
		// prints out standard deviation of numbers after standardDeviation method is executed
		System.out.printf("The standard deviation is %.5f%n", standardDeviation);
	}
	
	
	// method that takes 10 numbers entered and adds them together then divides them 
	// by 10 (number of inputs) for an averageto be return to main method 
	public static double mean (double [] x){
	    
	    
	    // will store the numbers as each one is added
	    double sum = 0;
	    
	    // takes each number and adds it to the sum
	    for (int i = 0; i < x.length; i++){
	        sum +=x[i];
	        
	    }
	    
	    // returns the average of added numbers 
	    return sum / x.length;
	    
	}
	
	public static double deviation (double [] x){
	    
	    
	    // calls mean method to calculate average
	    double average = mean(x);
	    
	    
	    // will store the sum of square differences
	    double sum = 0;
	    
	    
	    // calculated squares differences for each number
	    for (int i = 0; i < x.length; i++){
	        
	        sum+= Math.pow(x[i]- average, 2);
	        
	    }
	    
	    // calculates standard deviation 
	    double result = Math.pow(sum / (x.length - 1), 0.5);
	    
	    return result;
	    
	}

}

