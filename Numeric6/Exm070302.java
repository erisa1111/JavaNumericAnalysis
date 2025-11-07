package numeric6;
import numeric.*;

public class Exm070302 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		//Example 7.3.2
		double[][] coeff =
			{{ 10, -1,  2,  0,   6 },
			 { -1, 11, -1,  3,  25 },
			 {  2, -1, 10, -1, -11 },
			 {  0,  3, -1,  8,  15 }};
		LinearSystemSolver l = new LinearSystemSolver(coeff);
		new SystemDemoView("Gauss-Seidel", l);
		double[] initial = new double[coeff.length];
//		l.setNumIterations(2);
		l.setTolerance(1e-3);
		try {
			l.gaussSeidel(initial);
		}
		catch (ArithmeticException e) {}
	}

}
