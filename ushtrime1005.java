package analize2;

public class ushtrime1005 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 double tolerance = 1e-2; // Tolerance for convergence
	        int maxIterations = 100; // Maximum number of iterations

	        // Initial guess
	        double x1k_1 = 0.8;
	        double x2k_1 = 0.8;

	        for (int k = 1; k <= maxIterations; k++) {
	            // Calculate values for iteration k
	            double x1k = g1(x1k_1, x2k_1);
	            double x2k = g2(x1k, x2k_1);

	            // Calculate the infinite norm difference
	            double normDifference = Math.max(Math.abs(x1k - x1k_1), Math.abs(x2k - x2k_1));

	            // Check for convergence
	            if (normDifference < tolerance) {
	                System.out.println("Converged at iteration " + k);
	                System.out.println("x1k: " + x1k + ", x2k: " + x2k);
	                break; // Exit the loop if converged
	            }
	            System.out.print("x1k: "+x1k +" ");
	            System.out.print("x2k: "+x2k+" ");
	            System.out.print("norma infinit: "+normDifference+" ");
	            System.out.println("");

	            // Update values for next iteration
	            x1k_1 = x1k;
	            x2k_1 = x2k;
	            
	        }

	}
	public static double g1(double x1k_1,double x2k_1) {
		double x1k;
		x1k=(Math.pow(x1k_1,2)+Math.pow(x2k_1,2)+8)/10;
		return x1k;
	    
	}  

	public static double g2(double x1k_1, double x2k_1) {
		double x2k;
		x2k=((x1k_1*Math.pow(x2k_1,2))+x1k_1+8)/10;
		return x2k;
		
	} 
	

}
