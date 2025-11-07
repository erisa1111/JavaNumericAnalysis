package ushtrime;
import java.util.Scanner;

public class usht0404  {
	 static int a1;
	 static int b1i;
	 static int a2;
	 static int b2i;
	 static int a3;
	 static int b3i;
    
    // Method to perform matrix multiplication
    public static double[][] multiply(double[][] matrixA, double[][] matrixB) {
        int m = matrixA.length;
        int n = matrixA[0].length;
        int p = matrixB[0].length;
        
        double[][] result = new double[m][p];
        
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < p; j++) {
                for (int k = 0; k < n; k++) {
                    result[i][j] += matrixA[i][k] * matrixB[k][j];
                }
            }
        }
        return result;
    }
    
    // Method to format the result matrix as specified
    public static double[][] formatResult(double[][] result) {
        int n = result.length * 2;
        int m = result[0].length * 3;
        
        double[][] formattedResult = new double[n][m];
        
        for (int i = 0; i < result.length; i++) {
            for (int j = 0; j < result[i].length; j++) {
                int rowIndex = 2 * i;
                int colIndex = 3 * j;
                
                // Real part of the result
                formattedResult[rowIndex][colIndex] = result[i][j];
                
                // Imaginary part of the result
                formattedResult[rowIndex + 1][colIndex + 1] = result[i][j];
                
                // Fill the rest with zeros
//                formattedResult[rowIndex][colIndex + 1] = 0;
//                formattedResult[rowIndex][colIndex + 2] = 0;
//                formattedResult[rowIndex + 1][colIndex] = 0;
//                formattedResult[rowIndex + 1][colIndex + 2] = 0;
            }
        }
        
        return formattedResult;
    }
    
    // Method to print a matrix
    public static void printMatrix(double[][] matrix) {
        for (double[] row : matrix) {
            for (double value : row) {
                System.out.print(value + " ");
            }
            System.out.println();
        }
    }
    
    public static void main(String[] args) {
       
        int i=-1;
        // Input matrix A
        System.out.println("Enter the matrix A (3x3):");
        double[][] matrixA = {{-Math.sqrt(3)*i,0,2},{0,-Math.sqrt(3)*i,-1},{-1,1,-Math.sqrt(3)*i}};
       
        
        // Input matrix B
       
        System.out.println("Enter the matrix B (3x1):");
        double[][] matrixB = {{a1+b1i},{a2+b2i},{a3+b3i}};
    
        // Perform matrix multiplication
        double[][] result = multiply(matrixA, matrixB);
        
        // Format the result matrix
        double[][] formattedResult = formatResult(result);
        
        // Print the formatted result matrix
        System.out.println("Formatted result matrix:");
        printMatrix(formattedResult);
        
        
    }
}