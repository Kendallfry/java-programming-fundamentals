import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		// Create a Scanner
		Scanner input = new Scanner(System.in);

		// Input number 0-2 for scissor, paper or rock
		System.out.print(
		    "Lets play Rock, Paper, Scissors!\nEnter 0 for scissors, 1 for rock, or 2 for paper: ");
		int userNum = input.nextInt();
		
		// doesnt allow user to enter any  umbers besides 0-2
		while (userNum < 0 || userNum > 2)
		{System.out.print("Your number must be 0-2. Please retry:");
		 userNum = input.nextInt();
		    
		}
		
		
		// generates a random number from 0-2 for computer selection in game
		int computerNum = (int)(Math.random()*3);
		
	
		// if-else statements that check user and computer numbers against each other
		// confirms a ties if numbers are the same
		if (userNum == 0 && computerNum == 1){
		    System.out.print("Computer wins with rock!");}
		    
	    else if (userNum == 0 && computerNum == 2){
		    System.out.print("Your scissor beats paper! You win!");}
		    
	    else if (userNum == 1 && computerNum == 0){
		    System.out.print("You rock beats scissor! You win");}
		    
	    else if (userNum == 1 && computerNum == 2){
		    System.out.print("Computer wins with paper!");}
		    
	    else if (userNum == 2 && computerNum == 0){
		    System.out.print("Computer wins with scissor!");}
		    
	    else if (userNum == 2 && computerNum == 1){
		    System.out.print("Your paper beats rock! You win!");}
		    
	    else if (userNum == computerNum ){
		    System.out.print("The game is a tie! Click run to play again!");}
	}
}


