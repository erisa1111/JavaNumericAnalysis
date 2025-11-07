
public class InverseMethod extends Norma {

    static double[][] I = {{1, 0, 0}, {0, 1, 0}, {0, 0, 1}};

    public static void main(String[] args) {
//        double[][] aa = {{-4, 14, 0}, {-5, 13, 0}, {-1, 0, 2}};
//        double[] xx = {1, 1, 1};
//        power(3, aa, xx, Math.pow(10, -4), 50);
      //jonida
//		double[][] aa = {{2,1,1},{1,2,1},{1,1,2}};
//		double[] xx = {1,-1,2};
//		power(3,aa,xx,Math.pow(10, -4),13);
		//loreta
//		double[][] aa = {{1,-1,0},{-2,4,-2},{0,-1,2}};
//		double[] xx = {-1,2,1};
//		power(3,aa,xx,Math.pow(10, -4),50);
		//erisa
		double[][] aa = {{1,1,1},{1,1,0},{1,0,1}};
		double[] xx = {-1,0,1};
		power(3,aa,xx,Math.pow(10, -4),20);

		//merjeme
//		double[][] aa = {{4,2,1},{0,3,2},{1,1,4}};
//		double[] xx = {1,2,1};
//		power(3,aa,xx,Math.pow(10, -4),10);
    }

    public static double[] shumezimVektormeMatrice(double[][] a, double[] b) {
        int n = a.length;
        int m = b.length;
        double[] c = new double[m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                c[i] += a[i][j] * b[j];
            }
        }
        return c;
    }

    public static double shumezimVektormeVektor(double[] a, double[] b) {
        int n = a.length;
        double sum = 0;
        for (int i = 0; i < n; i++) {
            sum += a[i] * b[i];
        }
        return sum;
    }

    public static void power(int n, double[][] a, double[] x, double tol, int N) {
        double q = shumezimVektormeVektor(x, shumezimVektormeMatrice(a, x));
        q = q / shumezimVektormeVektor(x, x);
        int k = 1;
        int p = 0;
        for (int i = 0; i < n; i++) {
            if (Math.abs(x[i]) == normaInfinit(x)) {
                p = i;
                break;
            }
        }
        x = pjestim(x, x[p]);
        while (k < N) {
            double[] xo = {0, 0, 0};
            double[] y = solveLinearSystem(zbritje(a, shumezim(I, q)), x);
            if (allZero(y)) {
                System.out.println("q is an eigenvalue: " + q);
                System.exit(0);
            }
            double u = y[p];
            p = 0;
            for (int i = 0; i < n; i++) {
                if (Math.abs(y[i]) == normaInfinit(y)) {
                    p = i;
                    break;
                }
            }
            double ERR = normaInfinit(zbritje(x, pjestim(y, y[p])));
            x = pjestim(y, y[p]);
            print(x);
            if (ERR < tol) {
                u = 1.0 / u + q;
                System.out.println("The procedure was successful, u: " + u);
                for (double v : x) {
                    System.out.print(v + " ");
                }
                System.exit(0);
            }
            k++;
        }
        System.out.println("The maximum number of iterations exceeded. The procedure was unsuccessful.");
    }

    private static boolean allZero(double[] a) {
        int count = 0;
        for (double v : a) {
            if (v == 0) {
                count++;
            }
        }
        return count == a.length;
    }

    public static double[] pjestim(double[] a, double b) {
        double[] aa = new double[a.length];
        for (int i = 0; i < a.length; i++) {
            aa[i] = a[i] / b;
        }
        return aa;
    }

    public static double[][] shumezim(double[][] a, double b) {
        double[][] aa = new double[a.length][a.length];
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a.length; j++) {
                aa[i][j] = a[i][j] * b;
            }
        }
        return aa;
    }

    public static double[] zbritje(double[] a, double[] b) {
        double[] aa = new double[a.length];
        for (int i = 0; i < a.length; i++) {
            aa[i] = a[i] - b[i];
        }
        return aa;
    }

    public static double[][] zbritje(double[][] a, double[][] b) {
        double[][] aa = new double[a.length][a.length];
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a.length; j++) {
                aa[i][j] = a[i][j] - b[i][j];
            }
        }
        return aa;
    }

    public static void print(double[][] a) {
        for (double[] doubles : a) {
            for (double aDouble : doubles) {
                System.out.print(" " + aDouble);
            }
            System.out.println();
        }
    }

    public static void print(double[] a) {
        for (double v : a) {
            System.out.println(v);
        }
        System.out.println();
    }

    public static double[] solveLinearSystem(double[][] a, double[] b) {
        int n = a.length;
        double[][] augmentedMatrix = new double[n][n + 1];

        for (int i = 0; i < n; i++) {
            System.arraycopy(a[i], 0, augmentedMatrix[i], 0, n);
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
}