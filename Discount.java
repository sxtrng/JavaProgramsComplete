public class Discount {
	public static void main(String[] args) {

		double fullPrice = 19.99;
		double percentDiscount = 0.2;
		double dollarDiscount = fullPrice * percentDiscount;
		double salePrice = fullPrice - dollarDiscount;

		System.out.println("Full Price: $" + fullPrice);
		System.out.println("Percent Discount: 20%");
		System.out.printf("Dollar Amout Discounted: $%.2f\n",  dollarDiscount);
		System.out.printf("Sale Price: $%.2f\n",  salePrice);

	}
}