import java.util.Scanner;

public class AverageIntegerArray {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int numberOfElements = getIntegerInput(scanner, "Enter number of elements: ");

        int[] values = new int[numberOfElements];

        for (int i = 0; i < values.length; i++) {
            values[i] = getIntegerInput(scanner, "Enter Value: ");
        }

        printInteger(values);

        System.out.printf("Number of Elements: %d%n", numberOfElements);

        int summation = sumIntegers(values);
        System.out.printf("Sum: %d%n", summation);

        double average = averageIntegers(summation, numberOfElements);
        System.out.printf("Average: %.1f%n", average);

        scanner.close();

    }



    public static int getIntegerInput(Scanner scanner, String prompt) {
        System.out.print(prompt);

        while (!scanner.hasNextInt()) {
            System.out.println("Error: That is not a valid input.");

            scanner.next();

            System.out.print(prompt);
        }

        return scanner.nextInt();
    }


    

    public static void printInteger(int[] value) {

        System.out.println("Your Data: ");

        for (int v : value) {

            System.out.println(v);

        }

    }

    public static int sumIntegers(int[] ints) {

        int sumOfIntegers = 0;
        
        for (int i = 0; i < ints.length; i++) {
            sumOfIntegers += ints[i];
        }

        return sumOfIntegers;

    }

    public static double averageIntegers(double sum, double entries) {

        return sum / entries;

    }

}