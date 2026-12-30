// Rectangle Measurements: Create a method rectangleDetails() to calculate and print the area and perimeter of a rectangle.
public class Rectangle {
	static void rectangleDetails(){
		int length=12;
		int breadth=15;
		int area=length*breadth;
		int perimeter=2*(length+breadth);
		System.out.println("area of rectangle is  "+area);
		System.out.println("perimeter of rectanle is  "+perimeter);
	}
	public static void main(String[] args) {
		rectangleDetails();

	}

}
