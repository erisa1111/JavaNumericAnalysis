package ushtrime;

import numeric.DecimalFloating;

public class ushtrime9 {
	
	public static void main(String[] args) {
		ushtrime9 hej = new ushtrime9();
//		int[] bit = {1,0,0,1,0,1};
//		int[] bit = {1,0,1,0};
		
//		System.out.println(hej.convertNumber(bit));
//		System.out.println();
		double vleraDec = 0.1;
		double vleraDec2 = 0.4;
		

		String result = hej.convertToBit(vleraDec,5);
		System.out.println("0."+result);
		hej.returnValue(vleraDec);
		
		System.out.println("-=-=-=-=-=-=-=-=-=-");
		
		String result2 = hej.convertToBit(vleraDec2,5);
		System.out.println("0."+result2);
		hej.returnValue(vleraDec2);
	}
	
	public void returnValue(double x) {
		String result = convertToBit(x,5);
		
		String vlera = convertMantisa(result);
		double resultDouble = Double.valueOf(vlera);
		System.out.println(vlera);
		
		double absoluteProblem = absolute(x,resultDouble);
		double relativeProblem = relative(x,absoluteProblem);
		
		System.out.println();
		System.out.println("Gabimi absolut: "+absoluteProblem);
		System.out.println("Gabimi relativ: "+relativeProblem);
	}
	
	
	
	public String convertMantisa(String mantisa) {
		int[] varg = new int[mantisa.length()];
		double nr = 0;
		String result = "";
		
		for(int i =0;i<mantisa.length()-1;i++) {
			varg[i]=Integer.valueOf(mantisa.substring(i,i+1));
		}
		
		varg[mantisa.length()-1]=Integer.valueOf(mantisa.substring(mantisa.length()-1,mantisa.length()));
		
		for(int i =0;i<varg.length;i++) {
			nr+= varg[i]*Math.pow(2, -(i+1));
		}
		result+=nr;
		
		return result;
	}
	
	
	public double absolute(double x,double y) {
		DecimalFloating f = new DecimalFloating();
		f.setNumDigits(5);
		f.setRounding(DecimalFloating.ROUNDING);
		
		return f.fl(Math.abs(x-y));
	}
	
	public double relative(double x,double rel) {
		return rel/Math.abs(x);
	}
	
	public String convertToBit(double x,int digits) {
		String binary = "";
		int i =0;
		
		while(i<digits) {

			x=x*2;
			
			if(x>1.0) {
				x=x-1;
				binary += 1;
			}else {
				binary +=0;
			}
			

			i++;
		}
		
		return binary;
	}
	
	
	
	
	
	public int convertNumber(int[] x) {
		int[] varg = x;
		int nr = 0;
		
		for(int i =0;i<varg.length;i++) {
			System.out.println(varg[i]);
			nr+= varg[i]*Math.pow(2, (varg.length-1)-i);
		}
		
		return nr;
	}
	
	

}
