public class CustomInteger {
	public static void main(String[] args) {
		
		System.out.println(customRangeInteger(1, 10));

	}


    public static int customRangeInteger(int minimum, int maximum) {
    	return ((int)(Math.random() * maximum) + minimum);
    }

}