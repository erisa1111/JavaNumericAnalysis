package ushtrime;

public class ushtrime5 {

	public static void main(String[] args) {
		
		ushtrime5 a = new ushtrime5();
		
//		detyra 1
		
		double[][] varg = new double[5][5];
		varg[0][0] = 5;
		varg[1][0] = 10;
		varg[2][0] = 50;
		varg[3][0] = 100;
		varg[4][0] = 1000;
		
		for(int i =0;i<varg.length;i++) {
			for(int j =1;j<varg[i].length;j++) {
				varg[i][j] = a.fraction(varg[i][0],j);
			}
		}
		
		for(int i =0;i<varg.length;i++) {
			for(int j =0;j<varg[i].length;j++) {
				System.out.print(varg[i][j]+" | ");
			}
			System.out.println();
		}
		
		//detyra 2
		
//		double[] nrs = new double[42];
//		
//		for(int i =1;i<nrs.length;i++) {
//			nrs[i-1]=a.fibi(i);
//		}
//		
//		double x = (1+Math.sqrt(5))/2.0;
//		
//		double[] xat = new double[nrs.length];
//		
//		for(int i =1;i<xat.length;i++) {
//			
//			xat[i-1]=nrs[i]/nrs[i-1];
//			if(xat[i-1]==x) {
//				System.out.println("Numrat: "+nrs[i-1]);
//				System.out.println(i);
//				System.out.println(xat[i-1]);
//			}
//			
//		}
//		
//		System.out.println("X:"+x);
		
		
		
	}
	
	public double fraction(double n, int power) {
		
		return 1/Math.pow(n, power);
		
	}
	

	public double fibi(double n) {
		if(n<=1) {
			return n;
		}else {
			return fibi(n-1) + fibi(n-2);
		}
	}
	
	public double[] quadratic(double a,double b,double c) {
		double[] x1x2 = new double[2];
		
		x1x2[0] = (-b + Math.sqrt(b*b - 4*a*c))/2*a;
		x1x2[1] = (-b - Math.sqrt(b*b - 4*a*c))/2*a;
		
		return x1x2;
	}
	
	
	
	
}
