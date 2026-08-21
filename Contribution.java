public class Contribution {
	public static void main(String[] args) {

		double monthlyPay = 3000.00;
		double percentSaved = 0.05;
		double dollarsSaved = monthlyPay * percentSaved;

		System.out.printf("Your monthly wage is $%.2f.%n", monthlyPay);
		System.out.printf("You can save  5 percent, or  $%.2f.%n", dollarsSaved);
		
	}
}