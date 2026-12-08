import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		// Create a Scanner
		Scanner input = new Scanner(System.in);

		// x1 input
		System.out.print(
		    "Enter x1 value: ");
		double x1 = input.nextDouble();
		// y1 input
		System.out.print(
		    "Enter y1 value: ");
		double y1 = input.nextDouble();
		// x2 input
		System.out.print(
		    "Enter x2 value: ");
		double x2 = input.nextDouble();
		// y 2 input
		System.out.print(
		    "Enter y2 value: ");
		double y2 = input.nextDouble();

		// x3 input
		System.out.print(
		    "Enter x3 value: ");
		double x3 = input.nextDouble();
		// y3 input
		System.out.print(
		    "Enter y3 value: ");
		double y3 = input.nextDouble();
		
		// x4 input
		System.out.print(
		    "Enter x4 value: ");
		double x4 = input.nextDouble();
		// y4 input
		System.out.print(
		    "Enter y4 value: ");
		double y4 = input.nextDouble();
		
		// Values for line 1
        double a = y1 - y2;
        
        double b = -(x1 - x2);
        
        double e = (y1 - y2) * x1 - (x1 - x2) * y1;
        
        
        // Values for line 2
        double c = y3 - y4;

        double d = -(x3 - x4);
        
        double f = (y3 - y4) * x3 - (x3 - x4) * y3;
        
        
        // formula for cramer denominator
        double denominator = ((a * d) - (b * c ));
        
        
        
        if (denominator == 0){
            
            System.out.print("The equation has no solutions. The lines are parallel.");
        }
        
        else 
        {
            
        // cramers rule to find x
        double x = ((e * d) - (b * f )) / denominator;
        
        // cramers rule to find y
        double y = ((a * f) - (e * c )) / denominator;
        
           System.out.print("The intersecting point is at ("+ x +"," + y +")");
            
        }
	}
    
}

