package analize2;

public class GausSaidel {

	public static void main(String[] args) {
		 double[][] A = {{3, -1, 1}, {3, 6, 2}, {3, 3, 7}};
	        int n = 3;
	        double[] Xo = {0, 0, 0};
	        double[] b = {1, 0, 4};
	        Gaus(n, A, b, Xo, 0.001, 1000);
	    }

	    public static void Gaus(int n, double A[][], double b[], double Xo[], double TOL, int No) {
	        double[] x = new double[n];
	        double[] x1 = new double[n];
	        int k = 1;
	        while (k <= No) {
	            for (int i = 0; i < n; i++) {
	                x[i] = product(A, Xo, n, b, i);
	                //x1[i]=product1(A, x[i], n, b, i,product(A, Xo, n, b, i));
	                System.out.println("Zgjidhja  pas " + k + " iterations");
	                for (int t = 0; t < x1.length; t++) {
	                    System.out.println("x" + t + ": " + x1[t]);
	                }
	            }
	            if (norma_infinit(subtractVectors(x, Xo)) < TOL) {
	                System.out.println("Zgjidhja  pas " + k + " iterations");
	                for (int t = 0; t < x1.length; t++) {
	                    System.out.println("x" + t + ": " + x1[t]);
	                }
	                return; 
	            }
	            k++;
	           
	            System.arraycopy(x, 0, Xo, 0, n);
	        }
	        System.out.println("Maximum number of iterations reached.");
	    }

	    public static double product(double A[][], double Xo[], int n, double b[], int row) {
	        double sum = 0;
	        for (int j = (row+1); j < n; j++) {
	                sum += A[row][j] * Xo[j];    
	        }
	        double sum2 = 0;
	        for (int j = 0; j < (row-1); j++) {
	            //sum2 += A[row][j] * x;
	        }
	        return (-sum - sum2 + b[row]) / A[row][row];
	    }
//	    public static double product1(double A[][], double x, int n, double b[], int row, double prod1) {
//	        double sum2 = 0;
//	        for (int j = 0; j < (row-1); j++) {
//	            sum2 += A[row][j] * x;
//	        }
//	      
//	    }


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
