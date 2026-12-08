import java.util.Scanner;

public class Main{
    public static void main (String[] args){
        // scanner input
        Scanner input = new Scanner (System.in);
        
        // Employee name entry
        System.out.println("Enter the Employee name: ");
        String employee = input.nextLine();
        
        // Hours worked in the week entry
        System.out.println("Enter number of hours worked in a week: ");
        double hours = input.nextDouble();
        
        // Hourly pay rate entry
        System.out.println("Enter hourly pay rate: ");
        double rate = input.nextDouble();
        
        // Entry for Federal Tax rate
        System.out.println("Enter Federal Tax Withholding Rate between 0 and 1: ");
        double fedTax = input.nextDouble();
        
        
        // will only allow a user to enter a number between 0 and 1 to ensure rate remains from 0 - 100%
        while (fedTax > 1 || fedTax < 0) {
            System.out.println("Please enter a Federal tax rate between 0 and 1: ");
            fedTax = input.nextDouble();
        }
        
        // Entry for State Tax rate
        System.out.println("Enter State tax withholding rate between 0 and 1: ");
        double stateTax = input.nextDouble();
        
        // will only allow a user to enter a number between 0 and 1 to ensure rate remains from 0 - 100%
        while (stateTax > 1 || stateTax < 0) {
            System.out.println("Please enter a State tax rate between 0 and 1: ");
            stateTax = input.nextDouble();
        }
        

        // Variable to calculate values after taxes
        double grossPay = (hours * rate);
        double fedDeduct = grossPay * fedTax;
        double stateDeduct = grossPay * stateTax;
        double totalDeduct = fedDeduct + stateDeduct;
        double netPay = grossPay - totalDeduct;
        
        // print statements that will display emplyee information and calculation for pay and tax
        System.out.println("Employee name: " + employee);
        System.out.println("Hours worked: " + hours);
        System.out.printf("Pay Rate: $%.2f%n" , rate);
        System.out.printf("Gross pay: $%.2f%n" , grossPay);
        System.out.printf("Deductions: $%.2f%n" , totalDeduct);
        System.out.println("    Federal Withholding " + "(" + (fedTax * 100) + "%) " + "$" + fedDeduct);
        System.out.println("    State Withholding " + "(" + (stateTax * 100) + "%) "+ "$" + stateDeduct);
        System.out.printf("    Total Deduction: $%.2f%n" , totalDeduct );
        System.out.printf("Net Pay: $%.2f%n" , netPay);
    }
}

