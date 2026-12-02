// javac SolidRectangle.java

public class SolidRectangle {
	public static void main(String[] args) {

		System.out.println("Solid Rectangle");

		printSolidRectangle(5, 5);
		
	}


	public static void printSolidRectangle(int n, int m) {

		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= m; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}


}