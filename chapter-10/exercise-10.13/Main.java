// the program below perfroms the follwoing functions:
//  - takes an x,y cordiante within a rectangle and width height of a rectangle
//  - returns area of a rectangle
//  - returns the perimeter of a rectangle
//  - checks is points 3,3 are within a provided rectangle
//  - checks if provided rectange contains the entirety of another provided rectangle
//  - checks if provided rectange contains the a porttion of another provided rectangle


public class Main
{
	public static void main(String[] args) {
	    
	    // creates a rectangle of the MyRectangle2D class
		MyRectangle2D r1 = new MyRectangle2D(2, 2, 5.5, 4.9);

        // prints area for r1 rectangle
		System.out.println("Area: " + r1.getArea());
		
		
		/// prints perimeter for r1 rectangle
		System.out.println("Perimeter: " + r1.getPerimeter());
		
		// prints and checks if point 3,3 are within r1
		System.out.println("r1 contains rectangle: " + r1.contains(3,3));
		
		
		// prints and checks if new MyRectangle2D is fully withing r1
		System.out.println("r1 contains rectangle : " + r1.contains(new MyRectangle2D(4 , 5, 10.5, 3.2)));
		
		
		// prints and checks if ne MyRectangle2D is partially or fully within r1
		System.out.println("r1 overlaps rectangle: " + r1.overlaps(new MyRectangle2D(3 , 5, 2.3, 5.4)));
	}
}

// new class with x,y, width and height data fields
class MyRectangle2D {
	private double x;

	private double y;

	private double width;

	private double height;
	
	
// getter for x
	public double getX() {
		return x;
	}

// getter for y

	public double getY() {
		return y;
	}

// setter for x
	public void setX(double newX) {
		x = newX;
	}

// setter for y
	public void setY(double newY) {
		y = newY;
	}

// getter for width 
	public double getWidth() {
		return width;
	}

// getter for height 
	public double getHeight() {
		return height;
	}

// setter for width
	public void setWidth(double newWidth) {
		width = newWidth;
	}

// setter for height
	public void setHeight(double newHeight) {
		height = newHeight;
	}

// no args constructor that initializes variables x,y,width and height to be used in following methods
	public MyRectangle2D () {
		x = 0;

		y = 0;

		width = 1;

		height = 1;

	}

// constructor that takes parameters to be used when constructor is called in main method
	public MyRectangle2D (double x, double y, double width, double height) {

		this.x = x;
		this.y = y;
		this.width = width;
		this.height = height;
	}

// returns area 
	public double getArea() {
		return width * height;
	}


// returns perimeter
	public double getPerimeter() {
		return (2 * width) + (2 * height);
	}

// returns appropriate boolean upon checking if x,y cordinate is within given rectangle
	public boolean contains (double x, double y) {
	    
	    // calculats 4 boundries of rectangle

		double left = this.x - width / 2;

		double right = this.x + width/ 2;

		double top = this.y + height / 2;

		double bottom = this.y - height/ 2;


		if (x >= left && x <= right &&
		        y >= bottom && y <= top)
		{

			return true;

		}

		else
		{

			return false;
		}

	}

// returns appropriate boolean upon checking if x,y cordinate and height and width of a rectangle is within a given rectangle

	public boolean contains (MyRectangle2D r) {

		double rLeft = r.getX()- r.getWidth() / 2;

		double rRight = r.getX() + r.getWidth()/ 2;

		double rTop = r.getY() + r.getHeight() / 2;

		double rBottom =r.getY() - r.getHeight()/ 2;



		double left = this.x - width / 2;

		double right = this.x + width/ 2;

		double top = this.y + height / 2;

		double bottom = this.y - height/ 2;


		if (rLeft >= left && rRight <= right &&
		        rTop  <= top && rBottom >= bottom)
		{

			return true;

		}

		else
		{

			return false;
		}

	}

// returns appropriate boolean upon checking if x,y cordinate and height and width of a rectangle is partially or fully within a given rectangle

	public boolean overlaps (MyRectangle2D r) {

		double rLeft = r.getX()- r.getWidth() / 2;

		double rRight = r.getX() + r.getWidth()/ 2;

		double rTop = r.getY() + r.getHeight() / 2;

		double rBottom =r.getY() - r.getHeight()/ 2;



		double left = this.x - width / 2;

		double right = this.x + width/ 2;

		double top = this.y + height / 2;

		double bottom = this.y - height/ 2;


		if (rRight <= left || rLeft >= right ||
		        rBottom >= top || rTop <= bottom)
		{

			return false;

		}

		else
		{

			return true;
		}




	}
}

