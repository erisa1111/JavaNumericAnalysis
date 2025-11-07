package numeric6;
import numeric.*;

public class Exc020105 {
	public static void main(String[] args) {
		EquationSolver solver = new EquationSolver();
		solver.setTolerance(1E-4);
		new EquationDemoView(solver);
		Function f = new TestFunction();
		solver.bisection(f, 4, 4.5);
	}

	private static class TestFunction implements Function {
		public double value(double x) {
			return Math.tan(x) - x;
		}
	}
}
