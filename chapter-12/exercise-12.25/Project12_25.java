import java.util.Scanner;


public class Project12_25
{
	public static void main(String[] args) throws Exception {
		
		// create file reader for uploaded txt file
		java.io.File file = new java.io.File("project12_25.txt");
		
		// scanner input to read included txt file
		Scanner input = new Scanner (file);
		
		// variables salary total and staff count in upcoming while loop
		double assistantTotal = 0;
		int assistantCount = 0;
		
		double associateTotal = 0;
		int associateCount = 0;
		
		double fullTotal = 0;
		int fullCount = 0;
		
		
		
		// while loop that defines then reads through all names, roles and salaries in the txt file
		while (input.hasNext()){
		    
		    String firstName = input.next();
		    String lastName = input.next();
		    String role = input.next();
		    
		    double salary = input.nextDouble();
		    
		    // collection of if and if/else statements that will add salaries of each role and update the number of people
		    // in each role for each interation through the while loop.
		    if (role.equals("assistant")){
		        assistantTotal += salary;
		        
		        assistantCount++;
		        
		    }
		    
		   else if (role.equals("associate")){
		        associateTotal += salary;
		        
		        associateCount++;
		        
		    }
		    
		   else if (role.equals("full")){
		        fullTotal += salary;
		        
		        fullCount++;
		        
		    }
		    
		    
		}
		    
		    // prints total and averages for all roles seperatley and combined
		    System.out.printf("Assistant total: $%,.2f%n", (assistantTotal));
		    System.out.printf("Associate total: $%,.2f%n", (associateTotal));
		    System.out.printf("Full Professor total: $%,.2f%n", (fullTotal));
		    System.out.printf("Faculty total: $%,.2f%n", (assistantTotal + associateTotal + fullTotal));
		    System.out.printf("Assistant average: $%,.2f%n", (assistantTotal /assistantCount));
		    System.out.printf("Associate average: $%,.2f%n", (associateTotal /associateCount));
		    System.out.printf("Full Professor average: $%,.2f%n", (fullTotal /fullCount));
		    System.out.printf("Faculty average: $%,.2f%n", (assistantTotal + associateTotal + fullTotal) / (assistantCount + associateCount + fullCount));
		
		//closes file 
		input.close();
		
	}
	
}

