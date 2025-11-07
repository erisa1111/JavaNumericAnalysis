
public class usht29032024 {
	public static void main(String args[]) {
		double[][] a = { {(1.0)/2,0}, {((1.0)/4),1.0/2}};
		double[][] b = { {1,0}, {((1.0)/4),1.0/2}};
		double[][] c = { {0,1.0/2}, {((1.0)/2),0}};
		
		double[][] a1 = { { 0.6, 0.4 }, { 0.3, 0.7 } };
		konvergjon(c,0);
		konvergjon(b,0);
		//konvergjon(b,0);
		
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
	public static void  konvergjon(double [][]a, double threshold) {
		printMatrix(a);
		boolean result = false;
		int maxIterations = 1000; // Maximum number of iterations
        double[][] previous = a;

        for (int k = 2; k <= maxIterations; k++) {
            double[][] current = multiply(previous, a);
            System.out.println("A"+k);
            printMatrix(current);

            boolean NearZero = true;
            for (int i = 0; i < current.length; i++) {
                for (int j = 0; j < current[0].length; j++) {
                    if (Math.abs(current[i][j]) >= threshold) {
                        NearZero = true;
                    
                    }
                }
            }
            if (NearZero) {
                result=NearZero; // Matrix converges
            }
            else {
            	result=false;
            }

            previous = current;
        }
       System.out.println(result);
    

       // Matrix did not converge within the given iterations
		
	}
	public static boolean matricesEqual(double[][] mat1, double[][] mat2) {
	    if (mat1.length != mat2.length || mat1[0].length != mat2[0].length) {
	        return false;
	    }
	    for (int i = 0; i < mat1.length; i++) {
	        for (int j = 0; j < mat1[0].length; j++) {
	            if (mat1[i][j] != mat2[i][j]) {
	                return false;
	            }
	        }
	    }
	    return true;
	}
	
	public static boolean matricesConverge(double[][] mat1, double[][] mat2, double threshold) {
	    if (mat1.length != mat2.length || mat1[0].length != mat2[0].length) {
	        return false;
	    }

	    double maxDifference = 0.0;

	    for (int i = 0; i < mat1.length; i++) {
	        for (int j = 0; j < mat1[0].length; j++) {
	            double difference = Math.abs(mat1[i][j] - mat2[i][j]);
	            if (difference > maxDifference) {
	                maxDifference = difference;
	            }
	        }
	    }

	    return maxDifference <= threshold;
	}

}
