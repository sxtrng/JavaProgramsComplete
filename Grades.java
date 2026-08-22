import javax.swing.JOptionPane;

public class Grades {
    public static void main(String[] args) {


        int testScore;
        String input;

        input = JOptionPane.showInputDialog("Enter numeric test score: ");
        testScore = Integer.parseInt(input);

        if (testScore < 50) {
            JOptionPane.showMessageDialog(null, "Grade: F");
        } else if (testScore < 60) {
            JOptionPane.showMessageDialog(null, "Grade: D");
        } else if (testScore < 70) {
            JOptionPane.showMessageDialog(null, "Grade: C");
        } else if (testScore < 80) {
            JOptionPane.showMessageDialog(null, "Grade: B");
        } else if (testScore < 90) {
            JOptionPane.showMessageDialog(null, "Grade: A");
        } else {
            JOptionPane.showMessageDialog(null, "Grade: A (Honour Roll)");
        }


        System.exit(0);

    }
}