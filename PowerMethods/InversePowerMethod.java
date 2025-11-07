
public class InversePowerMethod {

    static double[][] I = {{1, 0, 0}, {0, 1, 0}, {0, 0, 1}};

    public static void main(String[] args) {
        double[][] a = {{-4, 14, 0}, {-5, 13, 0}, {-1, 0, 2}};
        double[] x = {1, 1, 1};
        double tol = Math.pow(10, -9);
        int maxIterations = 1000;

        inversePowerMethod(a, x, tol, maxIterations);
    }

    public static double[] multiplyMatrixVector(double[][] a, double[] b) {
        int n = a.length;
        double[] result = new double[n];
        for (int i = 0; i < n; i++) {
            result[i] = 0;
            for (int j = 0; j < n; j++) {
                result[i] += a[i][j] * b[j];
            }
        }
        return result;
    }

    public static double normInf(double[] x) {
        double max = Math.abs(x[0]);
        for (int i = 1; i < x.length; i++) {
            if (Math.abs(x[i]) > max) {
                max = Math.abs(x[i]);
            }
        }
        return max;
    }

    public static double[] normalize(double[] x) {
        double norm = normInf(x);
        for (int i = 0; i < x.length; i++) {
            x[i] /= norm;
        }
        return x;
    }

    public static double[][] subtractMatrices(double[][] a, double[][] b) {
        int n = a.length;
        double[][] result = new double[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                result[i][j] = a[i][j] - b[i][j];
            }
        }
        return result;
    }

    public static double[] subtractVectors(double[] a, double[] b) {
        double[] result = new double[a.length];
        for (int i = 0; i < a.length; i++) {
            result[i] = a[i] - b[i];
        }
        return result;
    }

    public static double[] solveLinearSystem(double[][] a, double[] b) {
        // Solving Ax = b using Gaussian elimination
        int n = a.length;
        double[][] augmentedMatrix = new double[n][n + 1];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                augmentedMatrix[i][j] = a[i][j];
            }
            augmentedMatrix[i][n] = b[i];
        }

        // Perform Gaussian elimination
        for (int i = 0; i < n; i++) {
            // Search for maximum in this column
            double maxEl = Math.abs(augmentedMatrix[i][i]);
            int maxRow = i;
            for (int k = i + 1; k < n; k++) {
                if (Math.abs(augmentedMatrix[k][i]) > maxEl) {
                    maxEl = Math.abs(augmentedMatrix[k][i]);
                    maxRow = k;
                }
            }

            // Swap maximum row with current row (column by column)
            for (int k = i; k < n + 1; k++) {
                double tmp = augmentedMatrix[maxRow][k];
                augmentedMatrix[maxRow][k] = augmentedMatrix[i][k];
                augmentedMatrix[i][k] = tmp;
            }

            // Make all rows below this one 0 in current column
            for (int k = i + 1; k < n; k++) {
                double c = -augmentedMatrix[k][i] / augmentedMatrix[i][i];
                for (int j = i; j < n + 1; j++) {
                    if (i == j) {
                        augmentedMatrix[k][j] = 0;
                    } else {
                        augmentedMatrix[k][j] += c * augmentedMatrix[i][j];
                    }
                }
            }
        }

        // Solve equation Ax = b for an upper triangular matrix A
        double[] x = new double[n];
        for (int i = n - 1; i >= 0; i--) {
            x[i] = augmentedMatrix[i][n] / augmentedMatrix[i][i];
            for (int k = i - 1; k >= 0; k--) {
                augmentedMatrix[k][n] -= augmentedMatrix[k][i] * x[i];
            }
        }

        return x;
    }

    public static void inversePowerMethod(double[][] a, double[] x, double tol, int maxIterations) {
        // Step 1: Set q = (x^T * A * x) / (x^T * x)
        double[] Ax = multiplyMatrixVector(a, x);
        double q = dotProduct(x, Ax) / dotProduct(x, x);
        int n = a.length;
        int k = 1;

        // Step 3: Find p such that |xp| = ||x||∞
        x = normalize(x);

        for (int i = 0; i < maxIterations; i++) {
            // Step 5: While (k ≤ N) do Steps 6–12

            // Step 6: Solve (A - qI)y = x
            double[][] qI = scalarMultiplyMatrix(I, q);
            double[][] A_minus_qI = subtractMatrices(a, qI);
            double[] y = solveLinearSystem(A_minus_qI, x);

            // Step 7: If the system does not have a unique solution
            if (isZeroVector(y)) {
                System.out.println("q is an eigenvalue: " + q);
                return;
            }

            // Step 8: Set μ = yp
            double mu = y[0];
            int p = 0;
            for (int j = 1; j < y.length; j++) {
                if (Math.abs(y[j]) > Math.abs(mu)) {
                    mu = y[j];
                    p = j;
                }
            }

            // Step 10: Set ERR = ||x - (y / yp)||∞
            double[] y_over_yp = scalarDivideVector(y, y[p]);
            double err = normInf(subtractVectors(x, y_over_yp));

            x = y_over_yp.clone();

            // Print iteration details
            System.out.printf("Iteration %d: Eigenvalue: %.12f, Eigenvector: ", k, mu);
            for (double v : x) {
                System.out.printf("%.12f ", v);
            }
            System.out.println();

            // Step 11: If ERR < TOL
            if (err < tol) {
                mu = (1.0 / mu) + q;
                System.out.println("The procedure was successful.");
                System.out.printf("Eigenvalue: %.12f\n", mu);
                System.out.print("Eigenvector: ");
                for (double v : x) {
                    System.out.printf("%.12f ", v);
                }
                System.out.println();
                return;
            }

            // Step 12: Set k = k + 1
            k++;
        }

        // Step 13: OUTPUT (‘Maximum number of iterations exceeded’)
        System.out.println("The maximum number of iterations was exceeded.");
    }

    public static double[] scalarDivideVector(double[] vector, double scalar) {
        double[] result = new double[vector.length];
        for (int i = 0; i < vector.length; i++) {
            result[i] = vector[i] / scalar;
        }
        return result;
    }

    public static double[][] scalarMultiplyMatrix(double[][] matrix, double scalar) {
        double[][] result = new double[matrix.length][matrix.length];
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                result[i][j] = matrix[i][j] * scalar;
            }
        }
        return result;
    }

    public static boolean isZeroVector(double[] vector) {
        for (double v : vector) {
            if (v != 0) return false;
        }
        return true;
    }

    public static double dotProduct(double[] a, double[] b) {
        double sum = 0;
        for (int i = 0; i < a.length; i++) {
            sum += a[i] * b[i];
        }
        return sum;
    }
}