package numeric6;
import numeric.*;

public class Exc020113 {
	public static void main(String[] args) {
		EquationSolver solver = new EquationSolver();
		solver.setTolerance(1E-4);
		new EquationDemoView(solver);
		Function f = new TestFunction();
		solver.bisection(f, 1, 2);
	}

	private static class TestFunction implements Function {
		public double value(double x) {
			return x*x*x - x - 1;
		}
	}
}
