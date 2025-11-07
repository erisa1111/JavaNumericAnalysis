package numeric6;
import numeric.LinearSystemEliminationDemoView;
import numeric.LinearSystemSolver;


public class Exm060104 {
	public static void main (String[] args) {
/*		double[][] coeff1 =
		{{ 1,  1,  1,  4},
		 { 2,  2,  1,  6},
		 { 1,  1,  2,  6}};
	
		LinearSystemSolver solver1 = new LinearSystemSolver(coeff1);
		new LinearSystemEliminationDemoView("Metoda e Gaussit", solver1);
		solver1.gauss();
*/
		double[][] coeff2 =
		{{ 1,  1,  1,  4},
		 { 2,  2,  1,  4},
		 { 1,  1,  2,  6}};

		LinearSystemSolver solver2 = new LinearSystemSolver(coeff2);
		new LinearSystemEliminationDemoView("Metoda e Gaussit", solver2);
		solver2.gauss();
	}

}
