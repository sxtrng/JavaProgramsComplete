import java.util.Scanner;

public class AddTwoDoublesTwo {
	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		
		double addendOne;
		double addendTwo;
		double summation;

		System.out.print("Enter Addend One: ");
		addendOne = scanner.nextDouble();

		System.out.print("Enter Addend Two: ");
		addendTwo = scanner.nextDouble();

		summation = addendOne + addendTwo;
		System.out.printf("%.2f + %.2f = %.2f%n", addendOne, addendTwo, summation);

		scanner.close();

	}
}