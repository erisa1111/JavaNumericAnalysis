package ushtrime;

public class ushtrime8 {

	public static void main(String[] args) {
		
		ushtrime8 klas = new ushtrime8();
		
		int[] vargu = {3,2,3,1,4,4};
		int[] koef = {1,2,3,4,5};
		
//		System.out.println(klas.sum(vargu));
//		System.out.println(klas.sum2(vargu,5));
//		System.out.println(klas.poliSum(koef, 2));
		klas.algoritmi(0.25,1E-6,8);
		
	}
	
	
	public int sum(int[] varg) {
		int sum =0;
		for(int i =0;i<varg.length;i++) {
			sum+=varg[i];
		}
		return sum;
	}
	
	public int sum2(int[] varg,int x) {
		
		if(varg.length>=1) {
			int sum = 1;
			
			for(int i =0;i<varg.length;i++) {
				sum = sum * (x-varg[i]);
			}

			return sum;
			
		}else {
			System.out.println("n should be >= than 1");
			return 0;
		}
		
	}
	
	public int poliSum(int[] koef,int x0) {
		
		int sum = 0;
		
		for(int i =0;i<koef.length;i++) {
			sum+= (koef[i] * Math.pow(x0,i));
		}
		
		return sum;
	}
	
	public void x1x2(double a,double b,double c) {
		double D = (b*b) - (4*a*c);
		double[] x1x2;
		
		if(a!=0 && b!=0) {
			x1x2 = new double[2];
		
		x1x2[0] = ((-b)+Math.sqrt(Math.pow(b, 2)-4*a*c))/2*a;
		x1x2[1] = ((-b)-Math.sqrt(Math.pow(b, 2)-4*a*c))/2*a;
		
		System.out.println("x1: "+x1x2[0]);
		System.out.println("x2: "+x1x2[1]);
		return;
		
		}else if(b!=0){
			
			double[] x1 = new double[1];
			x1[0]=-c/b;
			
			if(D==0) {
				x1x2 = new double[2];
				x1x2[0]=x1x2[1]=(-b/(2*a));
			}else if(D<0) {
				b=(Math.sqrt(-D)/(2*a));
				a= -b/(2*a);
				
				String x1Value = a+"+"+b+"i";
				String x2Value = a+"-"+b+"i";
				
				
				
			}
		}else {
			
		}
		
//		for(int i =0;i<x1x2.length;i++) {
//			
//		}
	}
	
	public void algoritmi(double x,double diff,int limit) {
		
		double left =(1-(2*x))/(1-x+(x*x));
		double right = (1+2*x)/(1+x+(x*x));
		
		if(x<1) {
			if(diff>Math.abs(right-left)) {
				System.out.println("Numri i termave te duhur: 1");
				return;
			}
			for(int i=1;i<limit;i++) {
				
				left += ((Math.pow(2,i)) * Math.pow(x,Math.pow(2, i)-1) - (Math.pow(2, i+1))*Math.pow(x,Math.pow(2,i+1)-1))
						
						/

						(1- Math.pow(x, Math.pow(2, i)) + Math.pow(x, Math.pow(2,i+1)));
				
				if(diff>Math.abs(right-left)) {
					System.out.println("Indeksi i termave te duhur: "+i);
					System.out.println("Left: "+left);
					System.out.println("Right: "+right);
					return;
				}
			}
		}
	}
}
