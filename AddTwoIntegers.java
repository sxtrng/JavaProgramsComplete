public class AddTwoIntegers {
    public static void main(String[] args) {


        int valueOne = 100;
        int valueTwo = 50;
        int valueThree = addTwo(valueOne, valueTwo);

        System.out.printf("%d + %d = %d%n", valueOne, valueTwo, valueThree);


    }

    public static int addTwo(int addendOne, int addendTwo) {

        return addendOne + addendTwo;

    }
}