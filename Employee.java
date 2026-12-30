//2. Employee Salary: Create a method employeeSalary() to declare basic salary, HRA and DA, then print the total salary.

public class Employee {
	static void employeeSalary() {
		int basicSalary=35000;
		int HRA=5000;
		int DA=3000;
		int totalSalary=basicSalary+HRA+DA;
		System.out.println("basicSalary  " + basicSalary);
		System.out.println("HRA  " + HRA);
		System.out.println("DA  " + DA);
		System.out.println("totalSalary  " + totalSalary);
	}
	public static void main(String[] args) {
		employeeSalary();

	}

}
