package numeric6;
import numeric.RadixFloating;

public class Exc010215 {
	public static void main(String[] args) {
		int[] mantissa = new int[53];
/*		// a.
		mantissa[0] = mantissa[1] = mantissa[4] = mantissa[7] = mantissa[8] = 1;
		int exponent = 2 + 8 + 1024 + 1 - 1023;
*/

		// b.
		mantissa[0] = mantissa[1] = mantissa[4] = mantissa[7] = mantissa[8] = 1;
		int exponent = 2 + 8 + 1024 + 1 - 1023;


/*		// c.
		mantissa[0] = mantissa[2] = mantissa[4] = mantissa[7] = mantissa[8] = 1;
		int exponent = 1 + 2 + 4 + 8 + 16 + 32 + 64 + 128 + 256 + 512 + 1 - 1023;
*/
/*
		// d.
		mantissa[0] = mantissa[2] = mantissa[4] = mantissa[7] = mantissa[8] = mantissa[52] = 1;
		int exponent = 1 + 2 + 4 + 8 + 16 + 32 + 64 + 128 + 256 + 512 + 1 - 1023;
*/

		RadixFloating rf = new RadixFloating(mantissa, exponent, 2);
		
//		rf.setSign(RadixFloating.NEGATIVE);
		
		System.out.println("Numri n� form�n");
		System.out.println("Binare: " + rf);
		System.out.println("Decimale: " + rf.toDouble());


 		//Exc010216
		mantissa[52] = 1;
		RadixFloating rfNextLarge = new RadixFloating(mantissa, exponent, 2);
		System.out.println("Numri paraprak n� form�n");
		System.out.println("Binare: " + rfNextLarge);
		System.out.println("Decimale: " + rfNextLarge.toDouble());

		mantissa[8] = 0;
		for (int i = 9; i < 53; i++) {
			mantissa[i] = 1;
		}
		RadixFloating rfNextSmall = new RadixFloating(mantissa, exponent, 2);
		System.out.println("Numri i ardhsh�m n� form�n");
		System.out.println("Binare: " + rfNextSmall);
		System.out.println("Decimale: " + rfNextSmall.toDouble());

	}

}
