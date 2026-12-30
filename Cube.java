// Return Cube: Create a method getCube() that calculates the cube of a number and returns the result.

package returntypeNoarg;

public class Cube {
	static double getCube() {
		double n=8;
		double cube=Math.pow(n, 3);
		 return cube;
		
		
	}
	public static void main(String[] args) {
		double result=getCube();
		System.out.println(result);

	}

}
