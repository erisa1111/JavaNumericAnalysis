
public class Power_Method {

    public static void main(String[] args) {
        double[][] a = {{-4, 14, 0}, {-5, 13, 0}, {-1, 0, 2}};
        double[] x = {1, 1, 1};
        double tol = Math.pow(10, -9);
        int maxIterations = 1000;

        powerMethod(a, x, tol, maxIterations);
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

    public static void powerMethod(double[][] a, double[] x, double tol, int maxIterations) {
        x = normalize(x);
        int n = a.length;
        double[] y = new double[n];
        double eigenvalue = 0;
        double err = 0;
        int p = 0;

        for (int k = 1; k <= maxIterations; k++) {
            y = multiplyMatrixVector(a, x);
            double newEigenvalue = y[0];
            for (int i = 1; i < y.length; i++) {
                if (Math.abs(y[i]) > Math.abs(newEigenvalue)) {
                    newEigenvalue = y[i];
                    p = i;
                }
            }
            y = normalize(y);

            err = normInf(subtractVectors(x, y));
            x = y.clone();

            // Print iteration details
            System.out.printf("Iteration %d: Eigenvalue: %.12f, Eigenvector: ", k, newEigenvalue);
            for (double v : x) {
                System.out.printf("%.12f ", v);
            }
            System.out.println();

            if (err < tol) {
                eigenvalue = newEigenvalue;
                System.out.println("The procedure was successful.");
                System.out.printf("Eigenvalue: %.12f\n", eigenvalue);
                System.out.print("Eigenvector: ");
                for (double v : x) {
                    System.out.printf("%.12f ", v);
                }
                System.out.println();
                return;
            }
        }
        System.out.println("The maximum number of iterations was exceeded.");
    }

    public static double[] subtractVectors(double[] a, double[] b) {
        double[] result = new double[a.length];
        for (int i = 0; i < a.length; i++) {
            result[i] = a[i] - b[i];
        }
        return result;
    }
}