// Return Total Salary: Create a method getTotalSalary() that calculates basic salary + HRA + DA and returns the total.
package returntypeNoarg;

public class TotalSalary {
	static int getTotalSalary() {
		int basicSal=32000;
		int HRA=4500;
		int DA=3000;
		int TotalSal=basicSal+HRA+DA;
		return TotalSal;
		
	}
	public static void main(String[] args) {
		int result=getTotalSalary();
		System.out.println(result);

	}

}
