package ushtrime;
import numeric.DecimalFloating;

public class ushtrime28 {
	public static void main(String[] args) {
		limitTrigonometrik(0.1);
	}
	public static void limitTrigonometrik(double x) {
		DecimalFloating f = new DecimalFloating();
		f.setNumDigits(4);
		f.setRounding(DecimalFloating.ROUNDING);
		double c = ((x * Math.cos(x)) - Math.sin(x)) / (1 - Math.cos(x));
		System.out.println(f.fl(c));
	}
	public static void limitMeTeoreme(double x) {
		double c = (x * (1 - ((Math.pow(x, 2)))));
	}
	public static void gabimiAbsolut(double p, double pp) {
		double gabimi = Math.abs(p - pp);
	}
	
	public static void gabimiRelativ(double r, double rr) {
		double gabimi = Math.abs((r - rr) / r);

	}
}
