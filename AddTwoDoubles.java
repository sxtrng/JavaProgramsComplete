public class AddTwoDoubles{
    public static void main(String[] args) {


        double valueOne = 1.1;
        double valueTwo = 9.9;
        double valueThree = addTwo(valueOne, valueTwo);

        System.out.printf("%.1f + %.1f = %.1f%n", valueOne, valueTwo, valueThree);


    }

    public static double addTwo(double addendOne, double addendTwo) {

        return addendOne + addendTwo;

    }
}