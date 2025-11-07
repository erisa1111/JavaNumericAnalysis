package ushtrime;

public class GaussianElimination {

	public static void main(String[] args) {
		// Example usage
		
		int n = 2; // Number of unknowns/equations
		double[][] A = { { 0.03000, 59.14,59.17 }, 
				          { 5.291, -6.130,46.78 }};
		double[] solution = solveLinearSystem(n, A);
        if (solution != null) {
			System.out.println("Solution:");
			for (int i = 0; i < n; i++) {
				System.out.println("x" + (i + 1) + " = " + solution[i]);
			}
		} 
        /*else {
			System.out.println("No unique solution exists.");
		}*/
	}
	public static double[] solveLinearSystem(int n, double[][] A) {
		 // Check if the matrix is square
        if (A.length != n || A[0].length != n + 1) {
            System.out.println("The linear system should be of n x n!");
            System.exit(0);
        }
		int[] NROW = new int[n];
		// Initialize NROW array
		//S1
		for (int i = 1; i <= n; i++) {
			NROW[i] = i;
		}
		//s2
		// Gaussian Elimination with Partial Pivoting
		for (int i = 1; i <= n - 1; i++) {
			//S3
			int p = findPivotRow(i, n, A, NROW);
			//S4
			if (A[NROW[p]][i] == 0) {
				// No unique solution exists
				return null;
			}
			//S5
			if (NROW[i] != NROW[p]) {
				swapRows(NROW, i, p);
			}
			//S6
			for (int j = i + 1; j < n; j++) {
				//S7
				double m = A[NROW[j]][i] / A[NROW[i]][i];
				//S8
				for (int k = i; k <= n; k++) {
					A[NROW[j]][k] -= m * A[NROW[i]][k];
				}
			}
		}
		//S9
	    if (A[NROW[n-1]][n-1]==0) {
	    	System.out.println("No unique solution exists.");
	    	System.exit(0);
	    }
		// Backward substitution
		double[] solution = new double[n];
		// Step 10
	    solution[n-1] = A[NROW[n-1]][n] / A[NROW[n-1]][n-1];
	    for (int i = n - 2; i >= 1; i--) {
	        // Step 11
	        solution[i] = A[NROW[i]][n];
	        for (int j = i + 1; j < n-1; j++) {
	            solution[i] -= A[NROW[i]][j] * solution[j];
	        }
	        solution[i] /= A[NROW[i]][i];
	    }
		return solution;
	}
	//metoda e S3
	private static int findPivotRow(int i, int n, double[][] A, int[] NROW) {
		int pivotRow = i;
		for (int p = i ; p < n; p++) {
			if (Math.abs(A[NROW[p]][i]) > Math.abs(A[NROW[pivotRow]][i])) {
				pivotRow = p;
			}
		}
		return pivotRow;
	}
	private static void swapRows(int[] NROW, int i, int p) {
		int temp = NROW[i];
		NROW[i] = NROW[p];
		NROW[p] = temp;
	}
}
