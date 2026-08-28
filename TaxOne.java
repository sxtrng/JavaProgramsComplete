public class TaxOne {
	public static void main(String[] args) {
		
		double subTotal;
		double taxRate;
		double taxAmount;
		double total;

		subTotal = 100.00;
		taxRate = 0.13;
		taxAmount = subTotal * taxRate;
		total = taxAmount + subTotal;

		System.out.printf("Sub Total: %.2f%nTax Rate: %.2f%nTax Paid: %.2f%nTotal: %.2f%n", subTotal, taxRate, taxAmount, total);

	}
}