import java.util.Scanner;

public class AnnualPayZero {
	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		
		double biWeeklyPay = 0.0;
		double annualPay = 0.0;

		System.out.print("Enter Your Bi-Weekly After-Tax Pay: ");
		biWeeklyPay = scanner.nextDouble();

		annualPay = biWeeklyPay * 26;

		System.out.printf("If you make $%.2f bi-weekly, you make $%.2f annually.\n", biWeeklyPay, annualPay);

		scanner.close();		
	}
}