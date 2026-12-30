// Product Bill: Create a method generateBill() to declare product price, quantity and discount percentage, then print the final bill amount.
public class ProductBill {
	static void generateBill(){
		double productPrice=250;
		int quantity=2;
		double disPerc=10;
		double total_amount=productPrice*quantity;
		double dis_amount=total_amount*disPerc/100;
		System.out.println(dis_amount);
		double finalBill=total_amount-dis_amount;
		System.out.println(finalBill);
		
	}
	public static void main(String[] args) {
		generateBill();
	}

}
//doubt in this 