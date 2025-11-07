package numeric6;

import numeric.DecimalFloating;

public class Exc010205 {
	public static void main(String[] args) {
		DecimalFloating f = new DecimalFloating();
		f.setNumDigits(3); // Exc010206-08
		f.setRounding(DecimalFloating.ROUNDING); // Exc010207-08
		double approx = f.fl(f.fl(-10*f.fl(Math.PI) + f.fl(6*f.fl(Math.E))) - f.fl(3.0/f.fl(62)));
		double exact = -10*Math.PI + 6*Math.E - 3.0/62.0;
		double absError = Math.abs(exact - approx);
		double relError = absError/Math.abs(exact);
		System.out.format("%20s %-10.1f\n", "Vlera e p�raf�rt:", approx);
		System.out.format("%20s %-10f\n", "Vlera e sakt�:", exact);
		System.out.format("%20s %10.6E\n", "Gabimi absolut:" , absError);
		System.out.format("%20s %10.6E\n", "Gabimi relativ:", relError);
	}
}
