package ushtrime;

public class linearSystem {

    public static double[] solveLinearSystem(int n, double[][] A) {
        int[] NROW = new int[n];

        // Step 1
        for (int i = 0; i < n; i++) {
            NROW[i] = i;
        }

        // Step 2
        for (int i = 0; i < n - 1; i++) {
            // Step 3
            int p = i;
            for (int j = i + 1; j < n; j++) {
                if (Math.abs(A[NROW[j]][i]) > Math.abs(A[NROW[p]][i])) {
                    p = j;
                }
            }

            // Step 4
            if (A[NROW[p]][i] == 0) {
                System.out.println("No unique solution exists");
                return null;
            }

            // Step 5
            if (NROW[i] != NROW[p]) {
                int temp = NROW[i];
                NROW[i] = NROW[p];
                NROW[p] = temp;
            }

            // Step 6
            for (int j = i + 1; j < n; j++) {
                // Step 7
                double m = A[NROW[j]][i] / A[NROW[i]][i];

                // Step 8
                for (int k = i; k <= n; k++) {
                    A[NROW[j]][k] -= m * A[NROW[i]][k];
                }
            }

            // Step 9
            if (A[NROW[n - 1]][n - 1] == 0) {
                System.out.println("No unique solution exists");
                return null;
            }
        }

        // Step 10
        double[] x = new double[n];
        x[n - 1] = A[NROW[n - 1]][n] / A[NROW[n - 1]][n - 1];

        // Step 11
        for (int i = n - 2; i >= 0; i--) {
            double sum = A[NROW[i]][n];
            for (int j = i + 1; j < n; j++) {
                sum -= A[NROW[i]][j] * x[j];
            }
            x[i] = sum / A[NROW[i]][i];
        }

        return x;
    }

    public static void main(String[] args) {
        int n = 3; // Number of unknowns and equations
        double[][] augmentedMatrix = {
                {2, 1, -1, 8},
                {-3, -1, 2, -11},
                {-2, 1, 2, -3}
        };

        double[] solution = solveLinearSystem(n, augmentedMatrix);
        if (solution != null) {
            System.out.print("Solution: ");
            for (double value : solution) {
                System.out.print(value + " ");
            }
        }
    }
}