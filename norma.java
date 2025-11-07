package analize2;

public class norma {

	public static void main(String[] args) {
		double[][] d = {{2,-1},{-1,2}};
		System.out.println(multiply(d,d));
		printMatrix(multiply(d,d));
		double[][] a = { {1.0,0.0}, {(1.0/4),(1.0/2)}};
		double [][] axa= multiply(a,a);
		double [][] axaxa= multiply(axa,a);
		double [][] axaxaxa=multiply(axaxa,a);
		System.out.println("A");
		printMatrix(a);
		System.out.println("AxA");
		printMatrix(axa);
		System.out.println("AxAxA");
		printMatrix(axaxa);
		System.out.println("AxAxAxA");
		printMatrix(axaxaxa);
		double[][] b = { { 0,2 }, {0,0} };
		double[][] A= {{1,2,3},{2,3,4},{3,4,6}};
		double[][] x= {{0},{-7},{5}};
		double[][] xT= {{-0.2},{-7.5},{5.4}};
		//System.out.println("shembull i ri");
		double [][] Axt=multiply(A,xT);
		double [][] Ax=multiply(A,x);
		//System.out.println("matrica Axt");
		printMatrix(Axt);
		//System.out.println("matrica Ax");
		printMatrix(Ax);
		double[][] AxtAx=subtractMatrices(Axt,Ax);
		//System.out.println("matrica Axt- Ax");
		printMatrix(AxtAx);
		//System.out.println(multiply(A,xT));
		//System.out.println();
		//System.out.println(Norma1(a));
		//System.out.println(Feb(a));
		
		double a_element = findLargestElement(a);
		double b_element = findLargestElement(b);
		System.out.println("Matrica A");
		printMatrix(a);
		//System.out.println(a_element);
		//System.out.println(b_element);
		System.out.println("Matrica B");
		printMatrix(b);
		double[][] matrica_Re = multiply(a, b);
		double max_MatricaRe = findLargestElement(matrica_Re);
		System.out.println(matrica_Re);
		System.out.println("Krahasimi nese max i A dhe max i B eshte me i vogel se Max A*B");
		System.out.println(krahaso(a_element, b_element, max_MatricaRe));

		double[][] mat1 = { { 1, 2, 3 }, { 4, 5, 6 } };

		double[][] mat2 = { { 2, 3 }, { 4, 5 }, { 6, 1 } };

		double[][] result = multiply(mat1, mat2);

		System.out.println("Result of matrix multiplication:");
		printMatrix(result);
		
		// shembulli 2
		System.out.println("shembulli 2");
		
		double[][] a1= {{5,-1},{2,3}};
		double[][] vektori= {{2},{-3}};
		double normainfA1=norma_infinitM(a1);
		double normainfvek=norma_infinitM(vektori);
		double[][] multMatrix=multiply(a1,vektori);
		double normainfRe=norma_infinitM(multMatrix);
		System.out.println(krahaso1(normainfA1, normainfvek,normainfRe) );
		double [] array= {2,-2,-1};
		System.out.println("norma infinit e vargut:");
		System.out.println(norma_infinit(array));
		

	}

	

	public static boolean krahaso(double a, double b, double c) {
		boolean result = c >=a * b;
		return result;
	}
	
	public static boolean krahaso1(double a, double b, double c) {
		boolean result = c <= a * b;
		return result;
	}

	public static double norma_infinit(double[] arr) {
		int i;
		double max = Math.abs(arr[1]);
		// System.out.println(max);
		for (i = 0; i < arr.length; i++) {
			double absValue = Math.abs(arr[i]); // Calculate the absolute value of the current element
			if (absValue > max) {
				max = absValue; // Update max if the absolute value of current element is greater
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

	public static double norma2(double[] arr) {
		double sum = 0;
		double result = 0;
		for (int i = 0; i < arr.length; i++) {
			sum = sum + Math.pow(arr[i], 2);
			result = Math.sqrt(sum);
		}
		return result;
	}

	public static double shembulli3(double[] arr) {
		double sum = 0;
		double result = 0;
		for (int i = 0; i < arr.length; i++) {
			sum = sum + Math.abs(arr[i]);
			result = sum;
		}
		return result;

	}
	/*
	 * public static double detyra2(double[] arr) { int n=arr.length; double xStart
	 * = 0.1; double xEnd = 1000.0;
	 * 
	 * /* for (double x = xStart; x <= xEnd; x++) { // Calculate each element of the
	 * array for the current value of x for (int i = 0; i < n; i++) { arr[i] =
	 * calculateElement(i, x); // Call a function to calculate the i-th element }
	 * 
	 * // Print the values of the array for the current value of x
	 * System.out.println("x = " + x + ": " + java.util.Arrays.toString(arr)); } } }
	 */

	public static boolean jobarazimi(double normady, double norma_infinit, double[] arr) {
		boolean result;
		if (normady >= norma_infinit && normady <= Math.sqrt(arr.length) * norma_infinit) {
			result = true;
		} else {
			result = false;
		}
		return result;
	}

	public static double norma1(double[][] a) {
		double maxSum = 0;
		for (int col = 0; col < a[0].length; col++) {
			double sum = 0; // Reset sum for each column
			for (int row = 0; row < a.length; row++) {
				sum += Math.abs(a[row][col]); // Summing absolute values
			}
			if (sum > maxSum) {
				maxSum = sum; // Update max sum if necessary
			}
		}
		return maxSum;
	}

	public static double[][] multiply(double[][] mat1, double[][] mat2) {
		int rows1 = mat1.length;
		int cols1 = mat1[0].length;
		int cols2 = mat2[0].length;

		if (cols1 != mat2.length) {
			// Matrices cannot be multiplied
			return null;
		}

		double[][] result = new double[rows1][cols2];

		for (int i = 0; i < rows1; i++) {
			for (int j = 0; j < cols2; j++) {
				for (int k = 0; k < cols1; k++) {
					result[i][j] += mat1[i][k] * mat2[k][j];
				}
			}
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

	public static double findLargestElement(double[][] matrix) {
		double largestElement = matrix[0][0]; // Initialize with the first element

		for (int row = 0; row < matrix.length; row++) {
			for (int col = 0; col < matrix[row].length; col++) {
				if (matrix[row][col] > largestElement) {
					largestElement = matrix[row][col]; // Update largestElement if current element is larger
				}
			}
		}

		return largestElement;
	}
	
	public static double Norma1(double[][] a) {
		double Sum = 0;
		for (int row = 0; row < a.length; row++) {
			for (int col = 0; col < a[0].length; col++) {
				Sum += Math.abs(a[row][col]);
			}
		}
		return Sum;
	}
	public static double Feb(double[][] a) {
		double Sum = 0;
		for (int row = 0; row < a.length; row++) {
			for (int col = 0; col < a[0].length; col++) {
				Sum +=Math.pow( Math.abs(a[row][col]),2);
			}
		}
		return Math.sqrt(Sum);
	}
	 public static double[][] subtractMatrices(double[][] matrix1, double[][] matrix2) {
	        // Check if the matrices have the same dimensions
	        if (matrix1.length != matrix2.length || matrix1[0].length != matrix2[0].length) {
	            throw new IllegalArgumentException("Matrices must have the same dimensions for subtraction.");
	        }

	        int rows = matrix1.length;
	        int cols = matrix1[0].length;
	        double[][] result = new double[rows][cols];

	        // Subtract corresponding elements of the matrices
	        for (int i = 0; i < rows; i++) {
	            for (int j = 0; j < cols; j++) {
	                result[i][j] = matrix1[i][j] - matrix2[i][j];
	            }
	        }

	        return result;
	    }

	//   550
	// - 150
	//--------
    //   400
	//   

}
