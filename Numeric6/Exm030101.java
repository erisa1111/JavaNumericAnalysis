package numeric6;
import numeric.*;

public class Exm030101 {
	public static void main(String[] args) {
		double[] x = { 2, 2.5, 4 };
		TestFunction f = new TestFunction();
		Matrix m = new Matrix(2, x.length);
		for (int j = 0; j < x.length; j++) {
			m.set(0, j, x[j]);
			m.set(1, j, f.value(x[j]));
		}

		AlgebraicPolynomial p = AlgebraicPolynomial.lagrange(m);
		new MatrixView("Koeficient�t e polinomit interpolues t� Lagrange-it",
				p.getCoefficient());

		double x0 = 3;
		System.out.println("Vlera e p�raf�rt p(" + x0 + ")=" + p.value(x0));
		System.out.println("Vlera e sakt� f(" + x0 + ")=" + f.value(x0));
	}

	private static class TestFunction implements Function {
		public double value(double x) {
			return 1.0 / x;
		}
	}
}
