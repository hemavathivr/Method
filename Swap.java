//Swap Two Numbers: Create a method swapNumbers() to swap two numbers using a third variable and print the values before and after swapping.

public class Swap {
	static void swapNumbers() {
		int a=10;
		int b=56;
		int c=a;
		a=b;
		b=c;
		System.out.println(a);
		System.out.println(b);
		//System.out.println(c);
		
	}
	public static void main(String[] args) {
		swapNumbers();
	}

}
