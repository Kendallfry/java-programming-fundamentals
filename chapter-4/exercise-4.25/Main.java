import java.util.Random;

public class Main {
    public static void main (String[] args){
        
        // Random class used to create objects for random uses
        Random random = new Random();
        
        // Random methods to populate random uppercase characters
        char randomUpper1 = (char) (random.nextInt(26) + 'A');
        char randomUpper2 = (char) (random.nextInt(26) + 'A');
        char randomUpper3 = (char) (random.nextInt(26) + 'A');
        
        // random numbers from 1 - 10
        int num1 = (int)(Math.random() * 10);
        int num2 = (int)(Math.random() * 10);
        int num3 = (int)(Math.random() * 10);
        int num4 = (int)(Math.random() * 10);
        
        // prints out a random vehicle plate according
        System.out.print("A random vehicle plate number: " + randomUpper1);
        System.out.print(randomUpper2);
        System.out.print(randomUpper3);
        System.out.print(num1);
        System.out.print(num2);
        System.out.print(num3);
        System.out.print(num4);
    }
}

