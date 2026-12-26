// Find the discounted amount and price
public class FindDiscountedValue{
	public static void main(String[] args){
		int fee = 125000  ;
		int discountPercent =10;
		int discountAmount = fee* discountPercent/100;
		int discountPrice= fee - discountAmount;
		System.out.println("The discount amount is INR:"+discountAmount +" and final discounted fee is INR:"+discountPrice );
	}
}