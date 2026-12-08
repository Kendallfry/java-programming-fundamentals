import java.util.Scanner;

public class Main {

	public static void main (String[]args) {
        // created scanner input
        
		Scanner input = new Scanner(System.in);
		
		// input for string
		System.out.println("Enter a string: ");
		String phone = input.nextLine();
		
		// convets all characters to upper case. This helps me shorten the code in my method
		phone = phone.toUpperCase();
		System.out.println(phone + " is translated to: ");
		
		// for loop that will iterate through each character in the phone varible
        int i;
		for (i=0; i<phone.length(); i++) {
		    
		    // variable that captires each character through the length of the phone varible
			char letter = phone.charAt(i);
			
			// checks if input in phone variable is an uppercase letter. 
			// if so, the getNumber method is called to convert the letter to an int
			// if statemnt print the converted letter
			if (letter >= 'A' && letter <= 'Z'){
			    System.out.print(getNumber(letter));
			}
			// print character if it is not a letter
			else {
			    System.out.print(letter);
			}
		}
	}

	public static int getNumber(char uppercaseLetter)

	{
	    
	   // created number varialbe to be used in method
	   int number = 0;
	   
	   // if and if else statements take the characters from phone varible and 
	   // converts them to corresponding nubmers below
	   
	   if(uppercaseLetter >= 'A' && uppercaseLetter<= 'C'){
	       number = 2;
	   }
	   else if(uppercaseLetter >= 'D' && uppercaseLetter<= 'F'){
	       number = 3;
	   }
	   else if(uppercaseLetter >= 'G' && uppercaseLetter<= 'I'){
	       number = 4;
	   }
	   else if(uppercaseLetter >= 'J' && uppercaseLetter<= 'L'){
	       number = 5;
	   }
	   else if(uppercaseLetter >= 'M' && uppercaseLetter<= 'O'){
	       number = 6;
	   }
	   else if(uppercaseLetter >= 'P' && uppercaseLetter<= 'S'){
	       number = 7;
	   }
	   else if(uppercaseLetter >= 'T' && uppercaseLetter<= 'V'){
	       number = 8;
	   }
	   else if(uppercaseLetter >= 'W' && uppercaseLetter<= 'Z'){
	       number = 9;
	   }
	   
	   return number;

	}

}

