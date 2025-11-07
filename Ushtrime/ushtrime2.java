package ushtrime;

import java.text.DecimalFormat;

import numeric.DecimalFloating;

public class ushtrime2 {

	public static void main(String[] args) {
		ushtrime2 a = new ushtrime2();
		
		double number = 0.100;
		DecimalFloating f = new DecimalFloating();
		f.setNumDigits(4);
		f.setRounding(DecimalFloating.ROUNDING);
		
//		System.out.println("Numri x pas funksionit = "+a.returnF(number));
//		System.out.println("Numri x pas funksionit me fl(x) = "+f.fl(a.returnFlxF(number)));
//		System.out.println("Gabimi relativ: " + a.relative(number));
//		
//		System.out.println("Poliomiali = "+a.returnPoliF(number));
//		System.out.println("Gabimi relativ i fl(x) "+ a.relative(a.returnFlxF(number)));
		
		double vleraSakt = a.returnFlxF(4);
		double vleraFlx = a.returnF(3);
		System.out.println("Numri :"+vleraSakt);
		System.out.println("Numri :"+vleraFlx);
		System.out.println("Gabimi relativ: "+a.relative(vleraSakt,vleraFlx));
		
	}
	
	public double returnFlxF(double x) {
		DecimalFloating f = new DecimalFloating();
		f.setNumDigits((int)x);
		f.setRounding(DecimalFloating.ROUNDING);
		
//		double fx = ((f.fl(x)*f.fl(Math.cos(x))-f.fl(Math.sin(x)))
//										/
//							(f.fl(x)-f.fl(Math.sin(x))));
//		return fx;
		
		double fx = (f.fl(((13/14.0) - (6/7.0))/(2*(Math.E)-5.4)));
		return fx;
		
	}
	
	public double returnF(int x) {

		DecimalFloating f = new DecimalFloating();
		f.setNumDigits(x);
		f.setRounding(DecimalFloating.ROUNDING);
		
		double fx = f.fl(((f.fl(f.fl((f.fl(13)/f.fl(14.0))) - f.fl((f.fl(6))/f.fl(7.0))))
								/
						f.fl((f.fl(2)*f.fl((Math.E))-f.fl(5.4)))));
		return fx;
		
	}
	
	public double returnPoliF(double x) {
		
		double fx = ((x*(1-(Math.pow(x, 2)/2))-(x-(Math.pow(x, 3)/6)))
									/
						(x-(x-(Math.pow(x, 3)/6))));
		return fx;
	}
	
	public double relative(double a, double b) {
		DecimalFloating f = new DecimalFloating();
		f.setNumDigits(3);
		f.setRounding(DecimalFloating.ROUNDING);
		double fx = f.fl(Math.abs(a - b)/Math.abs(a));
		return fx;
	}
	
}
