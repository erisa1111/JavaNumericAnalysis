package analize2;

public class ushtrime1705 {
	public static void main(String [] args) {
		double []array= {0,0};
		//System.out.println(F(array));
		System.out.println();
		printVector(F(array));
		System.out.println();
		printMatrix(Jakobiani(0,0));
		
	} 
	
	public static double [][] Jakobiani(double []x){
		double a;
		double b;
		double c;
		double d;
		int i;
		int j;
		for(i=0; i<x.length; i++) {
			
		      a= 2*x[i][j] -2*x2+2;{2, 2*x2}};
		      b=-2*x2+2
		      c=	2	  
		b=
		return a;
		
	}
	public static double[] F(double []x) {
		int i;
		double a=0;
		double b=0;
		for (i=0; i<=x.length; i++) {
			a =(x[0]*x[0]) - (x[1]*x[1]) + (2*x[1]);
			b=(2*x[0])+ (x[1]*x[1]) -6;
		}
		double []c= {a,b};
		return c;
		
	}
	
	public static double[][] inverse(double[][] matrix) {
	    int n = matrix.length;
	    double[][] augmentedMatrix = new double[n][2 * n];

	    // Initialize the augmented matrix with the original matrix on the left side
	    // and an identity matrix on the right side
	    for (int i = 0; i < n; i++) {
	        for (int j = 0; j < n; j++) {
	            augmentedMatrix[i][j] = matrix[i][j];
	            augmentedMatrix[i][j + n] = (i == j) ? 1.0 : 0.0;
	        }
	    }

	    // Gaussian elimination with partial pivoting
	    for (int i = 0; i < n; i++) {
	        // Partial pivoting: Find the row with the largest absolute value in the current column
	        int maxRow = i;
	        for (int j = i + 1; j < n; j++) {
	            if (Math.abs(augmentedMatrix[j][i]) > Math.abs(augmentedMatrix[maxRow][i])) {
	                maxRow = j;
	            }
	        }
	        // Swap the current row with the row having the largest absolute value
	        double[] temp = augmentedMatrix[i];
	        augmentedMatrix[i] = augmentedMatrix[maxRow];
	        augmentedMatrix[maxRow] = temp;

	        // Reduce the current column to have 1 at diagonal and 0 elsewhere
	        double divisor = augmentedMatrix[i][i];
	        for (int j = 0; j < 2 * n; j++) {
	            augmentedMatrix[i][j] /= divisor; // Ensure correct sign here
	        }

	        // Eliminate other rows
	        for (int j = 0; j < n; j++) {
	            if (j != i) {
	                double factor = augmentedMatrix[j][i];
	                for (int k = 0; k < 2 * n; k++) {
	                    augmentedMatrix[j][k] -= factor * augmentedMatrix[i][k];
	                }
	            }
	        }
	    }

	    // Extract the inverse matrix from the augmented matrix
	    double[][] inverseMatrix = new double[n][n];
	    for (int i = 0; i < n; i++) {
	        for (int j = 0; j < n; j++) {
	            inverseMatrix[i][j] = augmentedMatrix[i][j + n];
	        }
	    }

	    return inverseMatrix;
	}
	public static void printVector(double[] vector) {
        int n = vector.length;
        for (int i = 0; i < n; i++) {
  
            System.out.print(vector[i]+" ");
        }
    }
	
	public static void printMatrix(double[][] matrix) {
        int n = matrix.length;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
	
	 public static double[][] matrixMultiplication(double[][] matrix1, double[][] matrix2) {
	        int n = matrix1.length;
	        int m = matrix2[0].length;
	        int p = matrix2.length;
	        double[][] result = new double[n][m];
	        for (int i = 0; i < n; i++) {
	            for (int j = 0; j < m; j++) {
	                for (int k = 0; k < p; k++) {
	                    result[i][j] += matrix1[i][k] * matrix2[k][j];
	                }
	            }
	        }
	        return result;
	    }
	 
	 public static double[] sumVectors(double[] vector1, double[] vector2) {
	        if (vector1.length != vector2.length) {
	            throw new IllegalArgumentException("Vectors must have the same dimensions for subtraction.");
	        }
	        double[] result = new double[vector1.length];
	        for (int i = 0; i < vector1.length; i++) {
	            result[i] = vector1[i] + vector2[i];
	        }
	        return result;
	    }


}


