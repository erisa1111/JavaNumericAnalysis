package numeric6;
import numeric.RadixFloating;

public class Test {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		int[] mantissa = new int[52];
		mantissa[0] = mantissa[1] = mantissa[3] = mantissa[4] = 1;
		mantissa[5] = mantissa[8] = mantissa[12] = 1;
		int exponent = 4 + 1;
		RadixFloating rf = new RadixFloating(mantissa, exponent,2);
		System.out.println(rf);
		rf.setRadix(10);
		System.out.println(rf);
	}

}
