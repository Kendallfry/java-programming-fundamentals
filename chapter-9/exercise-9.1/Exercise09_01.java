public class Exercise09_01 {
	public static void main(String[] args) {
		// Write your code

        // Creates 1st rectangle 
		Rectangle rectangle1 = new Rectangle(4,40);
  
        // creates 2nd rectangle 
		Rectangle rectangle2 = new Rectangle(3.5,35.9);
		
		// gets and prints width of 1st rectangle 
		System.out.println("The width of the 1st rectangle is " + rectangle1.width);

        // gets and prints height of 1st rectangle 
		System.out.println("The height of the 1st rectangle is " + rectangle1.height);
		
        // gets and prints area of 1st rectangle 
		System.out.println("The area of the 1st rectangle is " + rectangle1.getArea());

        // gets and prints perimeter of 1st rectangle 
		System.out.println("The perimeter of the 1st rectangle is " + rectangle1.getPerimeter());
		
		// gets and prints width of 2nd rectangle 
		System.out.println("The width of the 2nd rectangle is " + rectangle2.width);

        // gets and prints height of 2nd rectangle 
		System.out.println("The height of the 2nd rectangle is " + rectangle2.height);

        // gets and prints area of 2nd rectangle 
		System.out.println("The area of the 2nd rectangle is " + rectangle2.getArea());

        // gets and prints perimeter of 2nd rectangle 
		System.out.println("The perimeter of the 2nd rectangle is " + rectangle2.getPerimeter());

	}
}

// creates rectangle class
class Rectangle {
	// Write your code

    // default width data field
	double width = 1;

    // default height data field
	double height = 1;

    // no args contructor for rectangle 
	Rectangle() {

	}

    // contructor with specified datafields for width and height 
	Rectangle(double newWidth, double newHeight) {



		width = newWidth;

		height = newHeight;

	}

    // returns area when called in main method
	double getArea() {

		return width * height;

	}

    // returns area when called in main method 
	double getPerimeter() {

		return (2 * width) + (2 * height);
	}
}

