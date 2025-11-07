package numeric6;
import numeric.DecimalFloating;

public class Exc010204 {
	public static void main (String[] args) {
		DecimalFloating f = new DecimalFloating();
		f.setNumDigits(3);
		double exact = 4.0/5.0+1.0/3.0;
		System.out.println("Sakt: " + exact);
		f.setRounding(DecimalFloating.CHOPPING);
		double chopping = f.fl(f.fl(4.0/5.0)+ f.fl(1.0/3.0));
		System.out.println("Me cungim: " + chopping);
		f.setRounding(DecimalFloating.ROUNDING);
		double rounding = f.fl(f.fl(4.0/5.0)+ f.fl(1.0/3.0));
		System.out.println("Me rrumbullakim: " + rounding);
		System.out.println("Gabimet relative");
		System.out.println("Me cungim: "
				+ Math.abs((exact-chopping)/exact));
		System.out.println("Me rrumbullakim: "
				+ Math.abs((exact-rounding)/exact));
	}
}
