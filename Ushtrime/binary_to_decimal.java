package ushtrime;

public class binary_to_decimal {
	public static void main(String[] args) {
	String binary_n = "0.1010";
	seperate(binary_n);
}

    public static boolean containsDot(String inputString) {
	return inputString.contains(".");
    }
    public static void seperate(String a) {
	boolean result = containsDot(a);
	if (result) {
		String b = a.substring(0, a.indexOf("."));
		String[] numberArray1 = b.split("\\s+");
		// Create an array to store the integers
		int[] intArray1 = new int[numberArray1.length];
		// Parse each string element to an integer
		int fuqia1 = 0;
		int rezultati1 = 0;
		double rezultati_fund1 = 0;
		for (int i = 0; i < numberArray1.length; i++) {
			intArray1[i] = Integer.parseInt(numberArray1[i]);
			rezultati1 = (int) (intArray1[i] * Math.pow(2, fuqia1++));
			rezultati_fund1 = rezultati_fund1 + rezultati1;
		}
		String c = a.substring(a.indexOf("."));
		String[] numberArray2 = c.split("\\s+");
		// Create an array to store the integers
		int[] intArray2 = new int[numberArray2.length];
		// Parse each string element to an integer
		int fuqia2 = -1;
		/*

		 * int rezultati2 = 0; double rezultati_fund2 = 0; for (int i = 0; i <

		 * numberArray2.length; i++) { intArray2[i] = Integer.parseInt(numberArray2[i]);

		 * intArray2[i] = Integer.parseInt(numberArray2[i]); rezultati2 = (int)

		 * (intArray1[i] * Math.pow(2, fuqia2--)); rezultati_fund2 = rezultati_fund2 +

		 * rezultati2; }

		 */
		int rezultati2 = 0;
		double rezultati_fund2 = 0;
		for (int i = 0; i < numberArray2.length; i++) {
			intArray2[i] = Integer.parseInt(numberArray2[i]);
			rezultati2 = (int) (intArray2[i] * Math.pow(2, fuqia2--));
			rezultati_fund2 = rezultati_fund2 + rezultati2;
		}
		double fund = rezultati_fund1 + rezultati_fund2 / Math.pow(2, numberArray2.length);
		System.out.println(fund);
		}
    }
}