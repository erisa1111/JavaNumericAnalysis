package analize2;

import java.util.Arrays;

public class ksuhti2 {
	static double[][] A = {{3, -1, 1}, {3, 6, 2}, {3, 3, 7}};
	static double[] b = {1, 0, 4};
	static double[][] B= {{10,-1,0},{-1,10,-2},{0,-2,10}};
	static double TOL = 0.001; // Tolerance
    static int No = 1000;
	public static void main(String[] args) {
		double[][] B= {{10,-1,0},{-1,10,-2},{0,-2,10}};
		//static double[][] A = {{3, -1, 1}, {3, 6, 2}, {3, 3, 7}};
	    //double[] b = {1, 0, 4};
	    double[] x_0 = {0, 0, 0}; // Initial vector x(0)
	    double[] x = {1, 1, 1}; // Target vector x
	    

	    //double TOL = 0.001; // Tolerance
	    //int No = 1000; // Maximum number of iterations
	    Jakobi(3, A, b, x_0, 0.001, 1000);

	    boolean converged = checkConvergence(Jakobi(3, A, b, x_0, TOL, No), x_0, x, divideByDiagonal(A), TOL,9);
	    if (converged) {
	        System.out.println("Convergence condition met.");
	    } else {
	        System.out.println("Convergence condition not met.");
	    }
	    printMatrix(divideByDiagonal(B));
	}
	public static boolean checkConvergence(double[] x_k, double[] x_0, double[] x, double[][] T, double TOL, int k) {
	    double[] difference_k = subtractVectors(x_k, x); // x(k) - x
	    double[] difference_0 = subtractVectors(x_0, x); // x(0) - x
	    double norm_difference_k = norma_infinit(difference_k); // ||x(k) - x||
	   // double norm_difference_0 = norma_infinit(difference_0); // ||x(0) - x||
	    double norm_T = norma_infinitM(T);
	    double norm_T_to_power_k = Math.pow(norm_T, k);
	    double factor = norm_T_to_power_k / (1 - norm_T);

	    double[] x_1 = Jakobix1(3, A, b, x_0, TOL, No); // Compute x(1)
	    double[] difference_1 = subtractVectors(x_1, x_0); // x(1) - x(0)
	    double norm_difference_1 = norma_infinit(difference_1); // ||x(1) - x(0)||

	    return norm_difference_k <= factor * norm_difference_1;
	}
	public static double[][] divideByDiagonal(double[][] matrix) {
	    int n = matrix.length;
	    double[][] result = new double[n][n];

	    for (int i = 0; i < n; i++) {
	        double diagonalElement = matrix[i][i]*-1;
	        for (int j = 0; j < n; j++) {
	            if (i != j) {
	                result[i][j] = matrix[i][j] / diagonalElement;
	            }
	        }
	        result[i][i] = 0; // Update the diagonal element to 0
	    }

	    return result;
	}
	public static void printMatrix(double[][] matrix) {
		for (double[] row : matrix) {
			for (double cell : row) {
				System.out.print(cell + " ");
			}
			System.out.println();
		}
	}
	public static double[] initializeC(double[][] A, double[] b) {
	    int n = A.length;
	    double[] C = new double[n];

	    for (int i = 0; i < n; i++) {
	        C[i] = b[i] / A[i][i];
	    }

	    return C;
	}
    public static double[] subtractVectors(double[] vector1, double[] vector2) {
        if (vector1.length != vector2.length) {
            throw new IllegalArgumentException("Vectors must have the same dimensions for subtraction.");
        }
        double[] result = new double[vector1.length];
        for (int i = 0; i < vector1.length; i++) {
            result[i] = vector1[i] - vector2[i];
        }
        return result;
    }
    public static double norma_infinit(double[] arr) {
        double max = Math.abs(arr[0]);
        for (int i = 1; i < arr.length; i++) {
            double absValue = Math.abs(arr[i]);
            if (absValue > max) {
                max = absValue;
            }
        }
        return max;
    }
    public static double norma_infinitM(double[][] matrix) {
		double maxRowSum = 0;

		for (int row = 0; row < matrix.length; row++) {
			double rowSum = 0;
			for (int col = 0; col < matrix[row].length; col++) {
				rowSum += Math.abs(matrix[row][col]); // Summing absolute values of each element in the row
			}
			maxRowSum = Math.max(maxRowSum, rowSum); // Update max row sum if necessary
		}

		return maxRowSum;
	}
    public static double[] Jakobi(int n, double A[][], double b[], double Xo[], double TOL, int No) {
    	double[] x = new double[n];
        int k = 1;
        double[][] T = divideByDiagonal(A); // Calculate T matrix
        double[] x_0 = new double[n]; // Initialize x(0) with all elements being 0
        double[] x_target = new double[n]; // Initialize x with all elements being 1
        Arrays.fill(x_target, 1); // Fill x with 1

        while (k <= No) {
            for (int i = 0; i < n; i++) {
                x[i] = product(A, Xo, n, b, i);
            }
            if (checkConvergence(x, x_0, x_target, T, TOL,k)) {
                System.out.println("Solution converged after " + k + " iterations");
                for (int t = 0; t < x.length; t++) {
                    System.out.println("x" + t + ": " + x[t]);
                    
                }
                break;
            }
            k++;
            System.arraycopy(x, 0, Xo, 0, n);
        }
        System.out.println("Maximum number of iterations reached.");
		return x_target;
    }

    public static double product(double A[][], double Xo[], int n, double b[], int row) {
        double sum = 0;
        for (int j = 0; j < n; j++) {
            if (j != row) {
                sum += A[row][j] * Xo[j];
            }
        }
        return (b[row] - sum) / A[row][row];
    }


    public static double[] subtractVectors1(double[] vector1, double[] vector2) {
        if (vector1.length != vector2.length) {
            throw new IllegalArgumentException("Vectors must have the same dimensions for subtraction.");
        }
        double[] result = new double[vector1.length];
        for (int i = 0; i < vector1.length; i++) {
            result[i] = vector1[i] - vector2[i];
        }
        return result;
    }
    
    //metode e njejte si jakobi por vetem qe na ndihmon me gjete iterimin e pare per x1 qe na duhet per vertetimin
    // e kushtit te dyte
    public static double[] Jakobix1(int n, double A[][], double b[], double Xo[], double TOL, int No) {
        double[] x = new double[n];
        int k = 1;
        while (k <= 1) {
            for (int i = 0; i <n; i++) {
                x[i] = product(A, Xo, n, b, i);
                System.out.println("Zgjidhja  pas " + k + " iterations");
                for (int t = 0; t < x.length; t++) {
                    System.out.println("x" + t + ": " + x[t]);
                }
            }
            if (norma_infinit(subtractVectors(x, Xo)) < TOL) {
                System.out.println("Zgjidhja  pas " + k + " iterations");
                for (int t = 0; t < x.length; t++) {
                    System.out.println("x" + t + ": " + x[t]);
                }
                return x; 
            }
            k++;
           
            System.arraycopy(x, 0, Xo, 0, n);
        }
        System.out.println("Maximum number of iterations reached.");
		return x;
    }
    }
    





