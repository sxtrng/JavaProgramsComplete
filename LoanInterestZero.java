import java.util.Scanner;

public class LoanInterestZero {
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);

		final int DAYS_IN_YEAR = 365;
		int loanPeriod = 90;

		double principalAmount = 2000.00;
		double interestRate = 0.0599;
		double dailyInterest;

		dailyInterest = interestRate / DAYS_IN_YEAR;
		dailyInterest = principalAmount * dailyInterest * DAYS_IN_YEAR;
		principalAmount += dailyInterest;

		System.out.printf("A $2000.00, %d-day loan will require a total repayment of $%.2f\n", 
			loanPeriod, principalAmount);

		scanner.close();

	}
}