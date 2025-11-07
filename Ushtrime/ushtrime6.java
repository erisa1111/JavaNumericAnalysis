package ushtrime;

import java.util.ArrayList;

import numeric.DecimalFloating;

public class ushtrime6 {

	public static void main(String[] args) {
		ushtrime6 a = new ushtrime6();
		

		DecimalFloating f = new DecimalFloating();
		f.setNumDigits(4);
		f.setRounding(DecimalFloating.ROUNDING);
		

		double[] x1x2 = a.quadratic(1/3.0,-123/4.0,1/6.0);
		
		System.out.println("x1: "+x1x2[0]);
		System.out.println("x2: "+x1x2[1]);
		
		
		System.out.println();
		
		
		double[] flx1x2 = a.flquadratic(1/3.0,-123/4.0,1/6.0);
		
		System.out.println("fl x1: "+flx1x2[0]);
		System.out.println("fl x2: "+flx1x2[1]);
		
		System.out.println();

		
		System.out.println("Gabimi relativ per x1: "+f.fl(a.relative(x1x2[0],flx1x2[0])));
		System.out.println("Gabimi relativ per x2: "+f.fl(a.relative(x1x2[1],flx1x2[1])));


		System.out.println();
		
		double[] x1x2alt = a.quadraticAlt(1/3.0,-123/4.0,1/6.0);
		double[] flx1x2alt = a.flquadraticAlt(1/3.0,-123/4.0,1/6.0);
		
		System.out.println("Gabimi relativ per x1 normal: "+f.fl(a.relative(x1x2alt[0],flx1x2alt[0])));
		System.out.println("Gabimi relativ per x2 normal: "+f.fl(a.relative(x1x2alt[1],flx1x2alt[1])));
	
		ArrayList<ArrayList<ArrayList<String>>> z = new ArrayList<>();
		
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();
		
		
		double[] x1x2b = a.quadratic(1.002,11.01,0.01265);
		
		System.out.println("x1: "+x1x2b[0]);
		System.out.println("x2: "+x1x2b[1]);
		
		System.out.println();
		
		
		double[] flx1x2b = a.flquadratic(1.002, 11.01, 0.01265);
		
		System.out.println("fl x1: "+flx1x2b[0]);
		System.out.println("fl x2: "+flx1x2b[1]);
		
		System.out.println();
		
		System.out.println("Gabimi relativ per x1: "+f.fl(a.relative(x1x2b[0],flx1x2b[0])));
		System.out.println("Gabimi relativ per x2: "+f.fl(a.relative(x1x2b[1],flx1x2b[1])));

		System.out.println();

		double[] x1x2altb = a.quadraticAlt(1.002, 11.01, 0.01265);
		double[] flx1x2altb = a.flquadraticAlt(1.002, 11.01, 0.01265);
		
		System.out.println("Gabimi relativ per x1 normal: "+f.fl(a.relative(x1x2altb[0],flx1x2altb[0])));
		System.out.println("Gabimi relativ per x2 normal: "+f.fl(a.relative(x1x2altb[1],flx1x2altb[1])));
		
	}
	
	public double[] quadratic(double a, double b, double c) {
		
		double[] x1x2 = new double[2];
		
		if(b>=0) {
		x1x2[0] = (-(2*c))/(b+Math.sqrt(Math.pow(b, 2)-(4*a*c)));
		x1x2[1] = (-b-Math.sqrt(Math.pow(b, 2)-4*a*c))/(2*a);
		}else {
		x1x2[0] = (-b+Math.sqrt(Math.pow(b, 2)-4*a*c))/(2*a);
		x1x2[1] = (2*c)/(-b+Math.sqrt(Math.pow(b, 2)-(4*a*c)));
		}
		
		
		
		return x1x2;
	}
	
	public double[] quadraticAlt(double a,double b,double c) {
		
		double[] x1x2 = new double[2];
		
		x1x2[0] = (-b+Math.sqrt(Math.pow(b, 2)-4*a*c))/(2*a);
		x1x2[1] = (-b-Math.sqrt(Math.pow(b, 2)-4*a*c))/(2*a);
		
		return x1x2;
	}
	
	public double[] flquadraticAlt(double a,double b,double c) {
		
		DecimalFloating f = new DecimalFloating();
		f.setNumDigits(4);
		f.setRounding(DecimalFloating.ROUNDING);
		
		double[] x1x2 = new double[2];
		
		x1x2[0] = f.fl(f.fl(f.fl(-b)+f.fl(Math.sqrt(f.fl(f.fl(Math.pow(f.fl(b), 2))-f.fl(4*f.fl(f.fl(a)*f.fl(c)))))))/f.fl(2*f.fl(a)));
		x1x2[1] = f.fl(f.fl(f.fl(-b)-f.fl(Math.sqrt(f.fl(Math.pow(f.fl(b), 2))-f.fl(4*f.fl(f.fl(a)*f.fl(c))))))/f.fl(2*f.fl(a)));
		
		return x1x2;
	}
	
	public double[] flquadratic(double a, double b, double c) {
		
		DecimalFloating f = new DecimalFloating();
		f.setNumDigits(4);
		f.setRounding(DecimalFloating.ROUNDING);
		
		double[] x1x2 = new double[2];
		
		if(b>=0) {
		x1x2[0] = f.fl(f.fl(-f.fl(2*f.fl(c)))/(f.fl(f.fl(b)+f.fl(Math.sqrt(f.fl(Math.pow(f.fl(b), 2)-f.fl(4*f.fl(a)*f.fl(c))))))));
		x1x2[1] = f.fl(f.fl(f.fl(-b)-f.fl(Math.sqrt(f.fl(Math.pow(f.fl(b), 2))-f.fl(4*f.fl(f.fl(a)*f.fl(c))))))/f.fl(2*f.fl(a)));
		}else {
		x1x2[0] = f.fl(f.fl(f.fl(-b)+f.fl(Math.sqrt(f.fl(f.fl(Math.pow(f.fl(b), 2))-f.fl(4*f.fl(f.fl(a)*f.fl(c)))))))/f.fl(2*f.fl(a)));
		x1x2[1] = f.fl(f.fl(2*f.fl(c))/f.fl(-f.fl(b)+f.fl(Math.sqrt(f.fl(Math.pow(b, 2))-f.fl((4*f.fl(a)*f.fl(c)))))));
		}
		
		return x1x2;
	}
	
	public double relative(double a,double b) {
		return Math.abs((a-b)/Math.abs(a));
	}

}
