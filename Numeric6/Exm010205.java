package numeric6;
import numeric.DecimalFloating;


public class Exm010205 {
	public static double relativeError(double exact, double approx) {
		return Math.abs((exact - approx) / exact);
	}
	
	public static void main (String[] args) {
		double a = 1.0;
//		double b = 10.0;
		double b = 62.1;
//		double c = 0.1;
		double c = 1.0;

		DecimalFloating f = new DecimalFloating();
		f.setNumDigits(4);
//		f.setNumDigits(2);

		
		double discriminant = b * b - 4 * a * c;
		double x1 = (-b + Math.sqrt(discriminant)) / (2 * a);
		double x2 = (-b - Math.sqrt(discriminant)) / (2 * a);

		double flDiscriminant = f.fl(f.fl(b) * f.fl(b) - 4 * f.fl(a) * f.fl(c));
		double flX1 = f.fl(f.fl(-b) + f.fl(Math.sqrt(flDiscriminant))) / f.fl(2 * f.fl(a));
		double flX2 = f.fl(f.fl(-b) - f.fl(Math.sqrt(flDiscriminant))) / f.fl(2 * f.fl(a));

		System.out.println("x1=" + x1);
		System.out.println("fl(x1)=" + flX1);
		System.out.println("Gabimi relativ: " + relativeError(x1, flX1));
		System.out.println();

		System.out.println("x2=" + x2);
		System.out.println("fl(x2)=" + flX2);
		System.out.println("Gabimi relativ: " + relativeError(x2, flX2));
		System.out.println();

		flX1 = f.fl(-2 * f.fl(c)) / f.fl(f.fl(b) + f.fl(Math.sqrt(flDiscriminant)));
		flX2 = f.fl(-2 * f.fl(c)) / f.fl(f.fl(b) - f.fl(Math.sqrt(flDiscriminant)));

		System.out.println("fl(x1)=" + flX1);
		System.out.println("Gabimi relativ: " + relativeError(x1, flX1));
		System.out.println();

		System.out.println("fl(x2)=" + flX2);
		System.out.println("Gabimi relativ: " + relativeError(x2, flX2));
	}
}
