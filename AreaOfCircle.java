//. Return Area of Circle: Create a method getCircleArea() that calculates the area of a circle and returns the result. Use 3.14 as PI.

package returntypeNoarg;

public class AreaOfCircle {
	static double getCircleArea() {
		double pi=3.14;
		double r=8;
		double area=pi*r*r;
		return area;
	}
	public static void main(String[] args) {
		double area=getCircleArea();
		System.out.println(area);

	}
}

