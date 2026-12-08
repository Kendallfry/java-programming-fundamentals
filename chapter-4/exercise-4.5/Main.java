import java.util.Scanner;

public class Main {
    public static void main (String[] args){
        
        // Scanner input
        Scanner input = new Scanner (System.in);
        
        // entry of number of sides and then length of the sides
        System.out.println("Enter the number of sides and then enter length: ");
        int sides = input.nextInt();
        double length = input.nextDouble();
        
        // formula to calculate the area
        double area = (sides * Math.pow(length,2)) / (4 * Math.tan(Math.PI/sides));
        
        System.out.println("The area of the polygon is " + area + ".");
    }
}
