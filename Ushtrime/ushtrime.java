package ushtrime;

public class ushtrime {
	public static void main(String args[]) {
	}
	public static Integer metoda(double x_0) {
		int n = 0;
		int vlera = 0;
		double x = 0.25;
		double formula = (1 - Math.pow(2, n) * Math.pow(x, 2 * n + 1))
				/ (1 - Math.pow(x, n + 1) + Math.pow(x, 2 * n + 2));
		double djathte = (1 + 2 * x) / (1 + x + x * x);
		double tol = Math.pow(10, -6);
		while (gabimiAbsolut(djathte, formula) < tol) {
		}
		return 1;
	}
	public static double gabimiAbsolut(double p, double pp) {
		double gabimi = Math.abs(p - pp);
		return gabimi;
	}
}
