import javax.swing.JOptionPane;

public class LoanQualifierOne {
	public static void main(String[] args) {

		double salary;
		double yearsEmployed;
		String userInput;

		userInput = JOptionPane.showInputDialog("Enter Annual Salary: ");
		salary = Double.parseDouble(userInput);
		userInput = JOptionPane.showInputDialog("Enter Years Employed: ");
		yearsEmployed = Double.parseDouble(userInput);

		if (salary >= 50000) {
			if (yearsEmployed >= 2) {
				JOptionPane.showMessageDialog(null, "You Qualify");
			} else {
				JOptionPane.showMessageDialog(null, "You  do notQualify, Must work for 2 or more years");
			}
		} else {
			JOptionPane.showMessageDialog(null, "You Do Not Qualify, Must Earn 50000 or more");
		}

		// if (salary >= 30000) {
		// 	if (yearsEmployed >= 2) {
		// 		JOptionPane.showMessageDialog(null, "You Qualify");
		// 	} else {
		// 		JOptionPane.showMessageDialog(null, "Must be 2 or more years");
		// 	}
		// } else {
		// 	JOptionPane.showMessageDialog(null, "Must be $30,000 or more");
		// }
		
		System.exit(0);

	}
}