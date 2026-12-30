// Return Simple Interest: Create a method getSimpleInterest() that calculates simple interest and returns the result.

package returntypeNoarg;

public class SimpleIntrest {
	static double getSimpleIntrest() {
		double principalAmount=50000;
		double rate=12;
		double time=3;
		double sI= principalAmount*rate*time/100;
		return sI;
		
		
	}
	public static void main(String[] args) {
		double s=getSimpleIntrest();
		System.out.println(s);

	}

}
