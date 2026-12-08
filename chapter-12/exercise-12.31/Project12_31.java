import java.util.Scanner;

// imports URl class that allows program to read files from the internet
import java.net.URL;

public class Project12_31
{
    // allows  exceptions if problem occurs connecting to the web
	public static void main(String[] args) throws Exception
	{
		Scanner input = new Scanner(System.in);
        
        // input for yeat
		System.out.print("Enter a year: ");
		int year = input.nextInt();

        // inmut for gender
		System.out.print("Enter a gender: ");
		String gender = input.next();

        // input for name
		System.out.print("Enter a name: ");
		String name = input.next();

        // boolean that will be used to check if a name is found in the while loop
		boolean found = false;

        // varible for website that will concantenate entered year with websites provided by pearson book
		String website = "https://liveexample.pearsoncmg.com/data/babynamesranking" + year + ".txt";

        // creates a URL object using the website address stored in the website variable
		URL url = new URL(website);
		
		
        // opens a connection to the online file and creates a Scanner to read its contents
		Scanner webInput = new Scanner(url.openStream());

        // while loop that reads through collection of ranks, and names on website
		while (webInput.hasNext()) {

            // varible that will be created as each line in the web page is read
			int rank = webInput.nextInt();
			String boyName = webInput.next();
			String boyCount = webInput.next();
			String girlName = webInput.next();
			String girlCount = webInput.next();
			
			
            // conditional statement that will print the rank of the year a gender and name is found
			if (gender.equalsIgnoreCase("m") && name.equalsIgnoreCase(boyName))
			{
				System.out.println(name + " is ranked #" + rank + " in the year " + year + ".");

				found = true;

				break;
			}

			else if (gender.equalsIgnoreCase("f") && name.equalsIgnoreCase(girlName))
			{
				System.out.println(name + " is ranked #" + rank + " in the year " + year + ".");

				found = true;

				break;
			}

		}

        // conditional statment that will inform user that the name entered is not on the list
		if (!found) {

			System.out.println("The name " + name + " is not ranked in year " + year + ".");


		}

        // closed the two scanner objects
		input.close();
		webInput.close();

	}
}
