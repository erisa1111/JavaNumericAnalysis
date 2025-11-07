package numeric6;
import numeric.*;

public class Exc0203m03 {
	public static void main(String[] args) {
		EquationSolver solver = new EquationSolver();
		solver.setTolerance(1E-7);
		solver.setNumIterations(10);

		Function f = new DiffFunc();

		new EquationDemoView("Metoda e Newton-it", solver);

		EquationDemoView.setNumSignificantDigits(10);

		try {
			solver.falsi(f, 0, 2);
		} catch (ArithmeticException e) {
			System.err.println(e.getMessage());
		}

}

	private static class DiffFunc implements Function {
		public double value(double x) {
			return x *x - 2;
		}
	}

}
