package numeric6;
import numeric.DecimalFloating;

public class Exm010201 {
	public static void main (String[] args) {
		DecimalFloating f = new DecimalFloating();
		double exact = Math.PI;
		f.setNumDigits(5);
		System.out.println("Sakt: " + exact);
		f.setRounding(DecimalFloating.CHOPPING);
		double chopping = f.fl(exact);
		System.out.println("Me cungim: " + chopping);
		f.setRounding(DecimalFloating.ROUNDING);
		double rounding = f.fl(exact);
		System.out.println("Me rrumbullakim: " + rounding);
		System.out.println("Gabimet relative");
		System.out.println("Me cungim: "
				+ Math.abs((exact-chopping)/exact));
		System.out.println("Me rrumbullakim: "
				+ Math.abs((exact-rounding)/exact));
	}
}
