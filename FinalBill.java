// Return Final Bill: Create a method getFinalBill() that calculates the final bill after applying a discount and returns the amount.

package returntypeNoarg;

public class FinalBill {
	static int generateFinalBill() {
		int price=12000;
		int quantity=2;
		int discountPer=5;
		int totalAmo=price*quantity;
		int discAmou=totalAmo*discountPer/100;
		int finallBill=totalAmo-discAmou;
		return finallBill;
	}
		
		
		

	public static void main(String[] args) {
		int finalAmountBill=generateFinalBill();
		System.out.println(finalAmountBill);
	}

}
