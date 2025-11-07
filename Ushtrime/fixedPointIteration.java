package ushtrime;

public class fixedPointIteration {

    public static void main(String[] args) {
        double p0 = 1; // Initial approximation
        double TOL = 1E-4; // Tolerance
        int N0 = 7; // Maximum number of iterations
        pikaFikse(p0,TOL,N0);
    }
    
    public static double g(double x) {
        // Replace this with the function definition you want to use
        return x*x-3;
    }
    public static double f_ndihmes(double x) {
		return (1/2)*((3/x)+x);
	}
    public static void pikaFikse(double p0, double TOL, int N0) {
    	 int i = 1;
         double p;

         while (i <= N0) {
             p=f_ndihmes(p0);
             p=g(p0);// Compute pi

             if (Math.abs(p - p0) < TOL) {
                 System.out.println("Approximate solution: p = " + p);
                 return; // Procedure successful, exit
             }

             i = i + 1;
             p0 = p; // Update p0
         }

         System.out.println("The method failed after " + N0 + " iterations");
    	
    }
}

