package numeric6;
import numeric.RadixFloating;

public class Exm010200 {
	public static void main(String[] args) {
		int[] mantissa = new int[53];

		mantissa[0] = mantissa[1] = mantissa[3] = mantissa[4] = mantissa[5] = mantissa[8]
				= mantissa[12] = 1;
		int exponent = 1 + 2 + 1024 - 1023;
		// Exponent adjustment
		exponent++;

		RadixFloating rf = new RadixFloating(mantissa, exponent, 2);
		
//		rf.setSign(RadixFloating.NEGATIVE);
		
		System.out.println("Numri n� form�n");
		System.out.println("Binare: " + rf);
		System.out.println("Decimale: " + rf.toDouble());

		// Next largest
		mantissa[52] = 1;
		RadixFloating rfNextLarge = new RadixFloating(mantissa, exponent, 2);
		System.out.println("Numri i ardhsh�m n� form�n");
		System.out.println("Binare: " + rfNextLarge);
		System.out.println("Decimale: " + rfNextLarge.toDouble());

		// Next smallest
		mantissa[12] = 0;
		for (int i = 13; i < 53; i++) {
			mantissa[i] = 1;
		}
		RadixFloating rfNextSmall = new RadixFloating(mantissa, exponent, 2);
		System.out.println("Numri paraprak n� form�n");
		System.out.println("Binare: " + rfNextSmall);
		System.out.println("Decimale: " + rfNextSmall.toDouble());
	}
}
