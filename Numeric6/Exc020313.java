package numeric6;
import numeric.*;

public class Exc020313 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		EquationSolver solver = new EquationSolver();
		solver.setTolerance(1E-4);
		Function f = new TestFunction();
		new EquationDemoView(solver);
		try {
			solver.secant(f, 0, 0.5);
		} catch (ArithmeticException e) {
			System.err.println(e.getMessage());
		}
	}

	private static class TestFunction implements Function {
		public double value (double x) {
			return 230* x * x * x * x + 18 * x * x * x + 9 * x * x - 221 * x - 9;
		}
	}
}
