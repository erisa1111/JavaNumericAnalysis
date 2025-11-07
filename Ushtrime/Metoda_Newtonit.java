package ushtrime;

public class Metoda_Newtonit {

	public static void main(String[] args) {
	Newton(1,1E-4,7);
	

	}
	public static double f(double x) {
		return (x*x)-3;
	}
	public static double f_derivati(double x) {
		return 2*x;
	}
	public static void Newton(double Po,double TOL,double No) {
	    double i=1;
	    double p;
	    while(i<=No) {
	    	p=Po-(f(Po))/(f_derivati(Po));
	    	if (Math.abs(p-Po)<TOL) {
	    		System.out.println(p +" "+i);
	    		System.exit(0);
	    	}
	    	i=i+1;
	    	Po=p;
	    }
	    System.out.println("Numri max i iteracioneve i tejkaluar");

	}

}
