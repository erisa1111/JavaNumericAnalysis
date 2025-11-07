package ushtrime;

public class gauss2 {

    public static void main(String[] args) {
        int n = 2; // Number of unknowns/equations
        double[][] A = { { 0.003000, 59.14, 59.17 }, 
                         { 5.291, -6.130, 46.78 }};
        
        /*double[][] A = { {2, 1, 3,10 }, 
                           { 15, 2, 5},
                           {1,3,1,3}};*/
        /*double[][] A = { {1, 1, 1,25 }, 
                          { 5, 3, 2,0},
                           {0,1,-1,6}};*/
        /*double[][] A = {  {1, 1, -1, 1}, 
                          {1, 1, 4, 2},
                          {2, -1, 2, 3}};*/
        double[] solution = solveLinearSystem(n, A);
        if (solution != null) {
            System.out.println("Solution:");
            for (int i = 0; i < n; i++) {
                System.out.println("x" + (i + 1) + " = " + solution[i]);
            }
        } else {
            System.out.println("No unique solution exists.");
        }
    }

    public static double[] solveLinearSystem(int n, double[][] A) {
        // Check if the linear system is square
        if (A.length != n || A[0].length != n +1) {
            System.out.println("The linear system should be of n x n!");
            System.exit(0);
        }

        int[] NROW = new int[n];
        // Initialize NROW array
        for (int i = 0; i < n; i++) {
            NROW[i] = i;
        }

        for (int i = 0; i < n - 1; i++) {
            int pivotRow = findPivotRow(i, n, A, NROW);
            if (A[NROW[pivotRow]][i] == 0) {
                System.out.println("No unique solution exists.");
                System.exit(0);
            }
            if (NROW[i] != NROW[pivotRow]) {
                swapRows(NROW, i, pivotRow);
            }

            for (int j = i + 1; j < n; j++) {
                double m = A[NROW[j]][i] / A[NROW[i]][i];
                for (int k = i; k <= n; k++) {
                    A[NROW[j]][k] -= m * A[NROW[i]][k];
                }
            }
        }

        if (A[NROW[n - 1]][n - 1] == 0) {
            System.out.println("No unique solution exists.");
            System.exit(0);
        }

        double[] solution = new double[n];
        solution[n - 1] = A[NROW[n - 1]][n] / A[NROW[n - 1]][n - 1];

        for (int i = n - 2; i >= 0; i--) {
            double sum = A[NROW[i]][n];
            for (int j = i + 1; j < n; j++) {
                sum -= A[NROW[i]][j] * solution[j];
            }
            solution[i] = sum / A[NROW[i]][i];
        }

        return solution;
    }

    private static int findPivotRow(int i, int n, double[][] A, int[] NROW) {
        int pivotRow = i;
        for (int p = i + 1; p < n; p++) {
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