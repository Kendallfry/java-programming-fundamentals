//imports date class from java util  package
import java.util.Date;

public class Exercise09_07 {
	public static void main(String[] args) {
	    
	    // creates new account with id and balance
		Account account1 = new Account(1122, 20000);

		// Sets annual interest rate
		account1.setAnnualInterestRate(4.5);

		// Withdraws amount from balance
		account1.withdraw(2500);

		// Deposits amount to balance
		account1.deposit(3000);

		// prints account balance
		System.out.println("Account balance: $" + account1.getBalance());

		// prints  monthly interest
		System.out.println("Monthly interest: $" +  account1.getMonthlyInterest());

		// prints date account was created
		System.out.println("Date created: " + account1.getDateCreated());
	}
}

class Account
{

	// data fields
	private int id = 0;

	private double balance = 0;

	private static double annualInterestRate = 0;

	private Date dateCreated;

    // no arg constructor that sets date if a no arg account is called
	Account() {
		dateCreated = new Date();
	}

    // account constructor that sets id, balance and creation date
	Account(int newId, double newBalance) {
		id = newId;
		balance = newBalance;
		dateCreated = new Date();
	}

	// returns the account ID
	public int getId() {
		return id;
	}

	// sets the account ID
	public void setId(int newID) {
		id = newID;
	}

    // method that returns monthly interest rate
	public double getMonthlyInterestRate() {
		return annualInterestRate / 1200;
	}

    // method that calculates monthly interest amount
	public double getMonthlyInterest() {
		return balance * getMonthlyInterestRate();
	}


    // method that adds amount to balance when called
	public void deposit (double amount) {
		balance += amount;
	}

    // method that returns balance when called 
	public double getBalance() {
		return balance;
	}

    // method that returns annual interes rate
	public double getAnnualInterestRate() {
		return annualInterestRate;
	}

	// Sets the annual interest rate
	public void setAnnualInterestRate(double newRate) {
		annualInterestRate = newRate;
	}

    // method that returns date
	public Date getDateCreated() {
		return dateCreated;
	}

    // method that updates balance after withdrawals
	public void withdraw(double amount) {
		balance = balance - amount;
	}
}

