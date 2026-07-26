public class ValidateStringLength {
	public static void main(String[] args) {


		System.out.println("Does the input string have the same number of characters as length?");

		System.out.println(checkLength("word", 3));
		System.out.println(checkLength("word", 4));
		System.out.println(checkLength("word", 5));

		
	}


	public static boolean checkLength(String input, int validLength) {

		return input.length() == validLength;

	}


}