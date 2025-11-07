package numeric6;
import numeric.*;

public class Exc070301 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		double[][] coeff =
			{ { 4, -1, 0, -1, 0, 0, 0 },
			{ -1, 4, -1, 0, -1, 0, 5 },
			{ 0, -1, 4, 0, 0, -1, 0 },
			{ -1, 0, 0, 4, -1, 0, 6 },
			{ 0, -1, 0, -1, 4, -1, -2 },
			{ 0, 0, -1, 0, -1, 4, 6 } };
		LinearSystemSolver l = new LinearSystemSolver(coeff);
		new SystemDemoView("Jaccobi", l);
		double[] initial = new double[coeff.length];
//		l.setNumIterations(2);
		//Exercise 7.3.3
		l.setTolerance(1e-3);
		try {
			l.jacobi(initial);
		}
		catch (ArithmeticException e) {}
		//Excercise 7.3.2
		new SystemDemoView("Gauss-Seidel", l);
		try {
			l.gaussSeidel(initial);
		}
		catch (ArithmeticException e) {}
	}

}
