public class WagesBasic {
	public static void main(String[] args) {
		

		System.out.println("\t***PAYROLL***");

		double hourlyRate = 25.00;
		double hours = 42.50;
		double grossPay = hourlyRate * hours;

		System.out.printf("Hours worked this week: %.2f%n", hours);
		System.out.printf("Hourly rate: %.2f%n", hourlyRate);
		System.out.printf("Gross pay: %.2f%n", grossPay);


	}
}