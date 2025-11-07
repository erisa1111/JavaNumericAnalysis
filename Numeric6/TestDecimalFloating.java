package numeric6;
/**

 * <p>File: TestDecimalFloating.java</p>
 * <p>Title: Numerical methods</p>
 * <p>Description: Course on numerical analysis</p>
 * <p>Date: June 2009</p>
 * @author Faton M. Berisha
 * @version 4.01
 */

import numeric.DecimalFloating;

public class TestDecimalFloating {
	public static void main(String[] args) {

		DecimalFloating f = new DecimalFloating();
		f.setNumDigits(3);
		f.setRounding(DecimalFloating.ROUNDING);
/*		double x = 123.0456789;
		System.out.println("Numri " + x + " n� aritmetik�n me pik� l�viz�se");
		for (int t = 11; t > 0; t--) {
			f.setNumDigits(t);
			System.out.print("me " + t + " shifra t� r�nd�sishme, ");
			f.setRounding(DecimalFloating.CHOPPING);
			System.out.print("me cungim " + f.fl(x));
			f.setRounding(DecimalFloating.ROUNDING);
			System.out.println(", me rrumbullakim " + f.fl(x));
		}
*/
/*		int t = 3;
		f.setNumDigits(t);
		f.setRounding(DecimalFloating.ROUNDING);
		System.out.println("Numri i shifrave t� r�nd�sishme: " + t
				+ ", me rrumbullakim:");
*/
		System.out.println("Mbledhja:");
		double x = 100.1, y = 0.1001;
		double flU = f.fl(f.fl(x) + f.fl(y));
		System.out.println(x + " + " + y + " = " + flU);
		double errorX = Math.abs(x - f.fl(x));
		double errorY = Math.abs(y - f.fl(y));
		double u = x + y;
		double errorU = Math.abs(u - flU);
		System.out.println("Gabimet absolute: "
				+ errorX + ", " + errorY + ", " + errorU);
		System.out.println("Gabimet relative: "
				+ errorX / Math.abs(x) + ", "
				+ errorY / Math.abs(y) + ", "
				+ errorU / Math.abs(u));

		System.out.println("Zbritja:");
		flU = f.fl(f.fl(x) - f.fl(y));
		System.out.println(x + " - " + y + " = " + flU);
		errorX = Math.abs(x - f.fl(x));
		errorY = Math.abs(y - f.fl(y));
		u = x - y;
		errorU = Math.abs(u - flU);
		System.out.println("Gabimet absolute: "
				+ errorX + ", " + errorY + ", " + errorU);
		System.out.println("Gabimet relative: "
				+ errorX / Math.abs(x) + ", "
				+ errorY / Math.abs(y) + ", "
				+ errorU / Math.abs(u));
/*
		System.out.println("Shum�zimi:");
		x1 = 100.1; x2 =.1002;
		y = f.fl(f.fl(x1) * f.fl(x2));
		System.out.println(x1 + " * " + x2 + " = " + y);
		errorX1 = Math.abs(x1 - f.fl(x1));
		errorX2 = Math.abs(x2 - f.fl(x2));
		x = x1 * x2;
		errorY = Math.abs(x - y);
		System.out.println("Gabimet absolute: "
				+ errorX1 + ", " + errorX2 + ", " + errorY);
		System.out.println("Gabimet relative: "
				+ errorX1 / Math.abs(x1) + ", "
				+ errorX2 / Math.abs(x2) + ", "
				+ errorY / Math.abs(x));

		System.out.println("Pjes�timi:");
		x1 = 100.1; x2 =.1002;
		y = f.fl(f.fl(x1) / f.fl(x2));
		System.out.println(x1 + " / " + x2 + " = " + y);
		errorX1 = Math.abs(x1 - f.fl(x1));
		errorX2 = Math.abs(x2 - f.fl(x2));
		x = x1 / x2;
		errorY = Math.abs(x - y);
		System.out.println("Gabimet absolute: "
				+ errorX1 + ", " + errorX2 + ", " + errorY);
		System.out.println("Gabimet relative: "
				+ errorX1 / Math.abs(x1) + ", "
				+ errorX2 / Math.abs(x2) + ", "
				+ errorY / Math.abs(x));
*/	}
}
