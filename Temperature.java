// Temperature Conversion: Create a method convertTemperature() to convert Celsius into Fahrenheit and print the result.

public class Temperature {
	static void convertTemperature() {
		int c=25;
		int fahrenheit=(c*9/5)+32;
		int cel=(fahrenheit-32)*5/9;
		System.out.println("celsius  "+cel);
		System.out.println("fahrenheit  "+fahrenheit);	}
	public static void main(String[] args) {
		convertTemperature();
	}

}
