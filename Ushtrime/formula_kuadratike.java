package ushtrime;
import numeric.DecimalFloating;

public class formula_kuadratike {
	public static void main(String[] args) {
		System.out.println(x_1(0.3333333, 30.75, 0.1666666));
		System.out.println(x_1_fl(0.3333333, 30.75, 0.1666666));
	}
	public static double errori_absolut(double x, double y) {
		double rezultati;
		rezultati = Math.abs(x - y);
		System.out.println("vlera e gabimit absolut |r-r*| eshte: " + rezultati);
		return rezultati;
	}
	public static double errori_relativ(double x, double y) {
		double rezultati;
		rezultati = Math.abs(x - y) / x;
		System.out.println("vlera e gabimit relativ |r-r*|/r eshte: " + rezultati);
		return rezultati;
	}
	public static double x_1(double a, double b, double c) {
		double x1 = 0;
		x1 = ((-b) + Math.sqrt(Math.pow(b, 2) - (4 * a * c))) / (2 * a);
		return x1;
	}
	public static double x_2(double a, double b, double c) {
		double x2 = 0;
		x2 = ((-b) - Math.sqrt(Math.pow(b, 2) - (4 * a * c))) / (2 * a);
		return x2;
	}
	public static double x_1_fl(double a, double b, double c) {
		DecimalFloating f = new DecimalFloating();
		f.setNumDigits(4);
		f.setRounding(DecimalFloating.ROUNDING);
		double x1 = 0;
		double a1 = f.fl(a);
		double b1 = f.fl(b);
		double c1 = f.fl(c);
		x1 = ((-b1) + Math.sqrt(Math.pow(b1, 2) - (4 * a1 * c1))) / (2 * a1);
		return x1;
	}
	public static double x_2_fl(double a, double b, double c) {
		DecimalFloating f = new DecimalFloating();
		f.setNumDigits(4);
		f.setRounding(DecimalFloating.ROUNDING);
		double x2 = 0;
		double a1 = f.fl(a);
		double b1 = f.fl(b);
		double c1 = f.fl(c);
		x2 = ((-b1) + Math.sqrt(Math.pow(b1, 2) - (4 * a1 * c1))) / (2 * a1);
		return x2;
	}
}


