package analize2;

public class GausSaidel1 {
	
	 public static void main(String[] args) {
	        double[][] A = {{3, -1, 1}, {3, 6, 2}, {3, 3, 7}};
	        int n = 3;
	        double[] Xo = {0, 0, 0};
	        double[] b = {1, 0, 4};
	        Gaus(n, A, b, Xo, 0.001, 1000);
	    }

	    public static void Gaus(int n, double A[][], double b[], double Xo[], double TOL, int No) {
	        double[] x = new double[n];
	        int k = 1;
	        double normDiff = Double.MAX_VALUE;
	        while (k <= No && normDiff >= TOL) {
	        	for (int i = 0; i < n; i++) {
	                double sum1 = 0; 
	                double sum2 = 0; 
	                for (int j = 0; j < n; j++) {
	                    if (j < i) {
	                        sum1 += A[i][j] * x[j];
	                    } else if (j > i) {
	                        sum2 += A[i][j] * Xo[j];
	                    }
	                }
	                x[i] = (b[i] - sum1 - sum2) / A[i][i];
	            }
	            normDiff = norma_infinit(subtractVectors(x, Xo));
	            System.arraycopy(x, 0, Xo, 0, n);
	            k++;
	        }
	        if (normDiff < TOL) {
	            System.out.println("Solution converged after " + (k - 1) + " iterations.");
	            for (int t = 0; t < x.length; t++) {
	                System.out.println("x" + t + ": " + x[t]);
	            }
	        } else {
	            System.out.println("Maximum number of iterations reached without convergence.");
	        }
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
	}