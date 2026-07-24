class MissingNumber {
	public static void main(String[] args) {
		
		int[] numbers = {0, 1, 2, 3, 4, 5, 7, 8, 9};

		System.out.println("Integers 0 through 9: ");
		for (int i = 0; i < numbers.length; i++) {
			System.out.print(numbers[i] + " ");
		}

		System.out.println();

		int missingNumber = missingNumber(numbers);
		System.out.printf("Did you notice that %d is missing?%n", missingNumber);

		}
	

		public static int missingNumber(int[] values) {

			int numberOfValues = values.length + 1;

			for (int i = 1; i <= numberOfValues; i++) {
				boolean foundMissingValue = false;
				for (int j = 0; j < numberOfValues - 1; j++) {
					if (values[j] == i) {
						foundMissingValue = true;
						break;
					}
				}
				if (!foundMissingValue)  {
					return i;
				}
			}
			return -1;
		}

	
}
