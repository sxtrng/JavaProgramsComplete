public class WithinRange {
	public static void main(String[] args) {
			
		System.out.println("Is the number between the minimum and maximum?");

		int minimum = 0;
		int maximum = 10;
		int number = 5;

		System.out.println("minimum: " + minimum);
		System.out.println("maximum: " + maximum);
		System.out.println("number: " + number);

		if (withinRange(number, minimum, maximum)) {
			System.out.printf("Yes %d is greater than %d and less than %d%n", number, minimum, maximum);
			System.out.println("minimum <= number <= maximum");
			System.out.printf("%d <= %d <= %d%n", minimum, number, maximum);
		} else {
			System.out.println("Not in range");
		}

		

	}


	public static boolean withinRange(int value, int minimum, int maximum) {
		return value >= minimum && value <= maximum;
	}
}
	
