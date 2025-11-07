package ushtrime;

public class fibonacii {

	public static void main(String[] args) {
		//System.out.println(fibonacci(6));
		printo_elementet(fibonacci(6));

	}
	public static double [] fibonacci(int n) {
        double vargu[]=new double [n];
        vargu[0]=1;
        vargu[1]=1;
        for(int i=2;i<n;i++) {
        	vargu[i]=vargu[i-1]+vargu[i-2];
        }
		return vargu;
	}
	public static void printo_elementet(double[] a) {
		for (int i=0;i<a.length;i++) {
			System.out.println(a[i]);
		}
		
	}

}
