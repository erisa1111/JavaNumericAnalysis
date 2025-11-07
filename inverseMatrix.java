package analize2;

public class inverseMatrix {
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

    public static void printMatrix(double[][] matrix) {
        int n = matrix.length;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

   
    
    public static double[][] upperMatrix(double[][] matrix) {
        int n = matrix.length;
        double[][] upper = new double[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                upper[i][j] = (j > i) ? matrix[i][j] : 0.0; // Exclude the diagonal elements
            }
        }
        return upper;
    }

    public static double[][] lowerMatrix(double[][] matrix) {
        int n = matrix.length;
        double[][] lower = new double[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                lower[i][j] = (j < i) ? matrix[i][j] : 0.0; // Exclude the diagonal elements
            }
        }
        return lower;
    }

    public static double[][] diagonalMatrix(double[][] matrix) {
        int n = matrix.length;
        double[][] diagonal = new double[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                diagonal[i][j] = (i == j) ? matrix[i][j] : 0.0;
            }
        }
        return diagonal;
    }
    public static double[][] negativeInverseDiagonalTimesSum(double[][] matrix) {
        int n = matrix.length;
        double[][] diagonal = diagonalMatrix(matrix);
        double[][] inverseDiagonal = inverse(diagonal);
        double[][] lower = lowerMatrix(matrix);
        double[][] upper = upperMatrix(matrix);
        double[][] sum = matrixAddition(lower, upper);

        // Multiply inverse diagonal with sum and negate the result
        return scalarMultiplication(-1, matrixMultiplication(inverseDiagonal, sum));
    }
    
    public static double[][] negativeInverseDiagonalPlusLowerTimesUpper(double[][] matrix) {
        int n = matrix.length;
        double[][] diagonal = diagonalMatrix(matrix);
        double[][] lower = lowerMatrix(matrix);
        double[][] sum = matrixAddition(diagonal, lower);
        double[][] inverseSum = inverse(sum);
        double[][] upper = upperMatrix(matrix);

        // Multiply inverse of (diagonal + lower) with upper
        return matrixMultiplication(inverseSum, upper);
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

    public static double[][] scalarMultiplication(double scalar, double[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;
        double[][] result = new double[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                result[i][j] = scalar * matrix[i][j];
            }
        }
        return result;
    }

    public static double[][] matrixAddition(double[][] matrix1, double[][] matrix2) {
        int n = matrix1.length;
        int m = matrix1[0].length;
        double[][] result = new double[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                result[i][j] = matrix1[i][j] + matrix2[i][j];
            }
        }
        return result;
    }
    
    public static void main(String[] args) {
    	 double[][] matrix = {
    		        {1, 1, 1},
    		        {1, 1, 0},
    		        {1, 0, 1}
    		    };

    		    double[][] inverseMatrix = inverse(matrix);

    		    System.out.println("Original Matrix:");
    		    printMatrix(matrix);

    		    System.out.println("Inverse Matrix:");
    		    printMatrix(inverseMatrix);

    		    System.out.println("Upper Matrix:");
    		    printMatrix(upperMatrix(matrix));

    		    System.out.println("Lower Matrix:");
    		    printMatrix(lowerMatrix(matrix));

    		    System.out.println("Diagonal Matrix:");
    		    printMatrix(diagonalMatrix(matrix));

    		    double[][] result1 = negativeInverseDiagonalTimesSum(matrix);
    		    double[][] result2 = negativeInverseDiagonalPlusLowerTimesUpper(matrix);

    		    System.out.println("Result of -(diagonalMatrix)^(-1) * (lowerMatrix + upperMatrix):");
    		    printMatrix(result1);

    		    System.out.println("Result of -(diagonalMatrix + lowerMatrix)^(-1) * (upperMatrix):");
    		    printMatrix(result2);


}}
