package ushtrime;

public class metoda_pergjysmimit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  double a = 1.0; // Endpoint a
	        double b = 3.0; // Endpoint b
	        double TOL = 0.0001; // Tolerance
	        int N0 = 100; // Maximum number of iterations
	        bisection(a,b,TOL,N0);


	}
	
	 public static double f(double x) {
	        // Replace this with the function definition you want to use
	        return x * x * x - 2 * x - 5;
	    }
	
	 public static void bisection(double a,double b, double TOL, int N0 ) {
	    
	        int i = 1;
	        double FA = f(a);

	        while (i <= N0) {
	            double p = a + (b - a) / 2; // Compute pi
	            double FP = f(p);

	            if (FP == 0 || (b - a) / 2 < TOL) {
	                System.out.println("Approximate solution: p = " + p);
	                return; // Procedure successful, exit
	            }

	            i = i + 1;

	            if (FA * FP > 0) {
	                a = p; // Compute ai, bi
	                FA = FP;
	            } else {
	                b = p;
	            }
	        }

	        System.out.println("Method failed after " + N0 + " iterations");
	    }

}
