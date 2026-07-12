import java.util.Scanner;

public class CreateAndDisplayDoubles {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double[] values = new double[5];

        System.out.println("Enter 5 data points: ");

        for (int i = 0; i < values.length; i++) {
            values[i] = getDoubleInput(scanner, "Enter Value: ");
        }

        printDouble(values);

        scanner.close();

    }

    public static double getDoubleInput(Scanner scanner, String prompt) {
        System.out.print(prompt);

        while (!scanner.hasNextDouble()) {
            System.out.println("Error: That is not a valid input.");

            scanner.next();

            System.out.print(prompt);
        }

        return scanner.nextDouble();
    }


    public static void printDouble(double[] value) {

        System.out.println("Your Data: ");

        for (double v : value) {

            System.out.println(v);

        }

    }

}
