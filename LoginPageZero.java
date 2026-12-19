import java.util.Scanner;

public class LoginPageZero {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String userName = "user";
        String userInputName;

        System.out.print("Enter user name: ");
        userInputName = scanner.nextLine();

        if (userInputName.equalsIgnoreCase(userName)) {
            System.out.println("Username is Correct");
        } else {
            System.out.println("Username is Incorrect");
        }

        scanner.close();
    }
}
