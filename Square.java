//Return Square: Create a method getSquare() that calculates the square of a number and returns the result.
package returntypeNoarg;

public class Square {
	static int getSquare() {
		int n=7;
		int sqr=n*n;
		return sqr;
		
		
	}
	public static void main(String[] args) {
		int sqr1=getSquare();
		System.out.println(sqr1);
	}

}
