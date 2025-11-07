package ushtrime;

public class ushtrime3 {

	public static void main(String[] args) {
		ushtrime3 a = new ushtrime3();
		//metoda e pikes fikse
		
		//max (+-1) = 0
		
		//detyra 1
		System.out.println(a.findP(-1/3.0,Math.pow(10,-6),8));

		//detyra 2
		//perdor metoden e pikes fikse per te percaktuar 10^-3 per ek x^4-3x^2-3=0
//		System.out.println("Pika fikse: "+a.findP(1,Math.pow(10,-2),20));
		
		//detyra 3
		//gjeni 0't e f(x) = 2x^2 - x me metoden e pikes fikse me pike fillestare p0=0.1
//		System.out.println("Pika fikse: "+a.findP(0.1, Math.pow(10,-12), 10));
		
		//detyra 4
		//perdor algoritmet algjebrike per te treguar se secila prej ketyre funksioneve ka nje pike fikse ne fund ku f(p) = 0, f(x) = x*x*x*x   + 2*x*x   - x   - 3
		//a) g1(x) = (3 + x - 2*x*x)^(1/4.0)
		//b) g2(x) = ((x+3-x*x*x*x)/2.0)^(1/2.0)
		//c) g3(x) = ((x=3)/(x*x+2))^(1/2.0)
		//d) g4(x) = (3*x*x*x*x + 2*x*x + 3)/(4*x*x*x + 4*x - 1)

		//detyra 5
//		System.out.println("Pika fikse: "+a.findP(Math.pow(21,1/3.0), Math.pow(10,-12), 50));
		
		
	}
	
	public double findP(double p0, double tol, int maxN) {
		double p;
		
		for(int i=1;i<=maxN;i++) {
			
			p = function(p0);
			
			if(Math.abs(p-p0)<tol) {
				System.out.println("Iterimi i "+i+"-te");
				return p;
			}
			
			System.out.println("p"+i+": "+p);
			p0=p;
			
		}
		
		System.out.println("Numri max i iterimeve ka tejkaluar");
		return -1;
	}
	
	public double function(double x) {
		//detyra 1
		return (x*x-1)/3.0;
		
		//detyra 2
//		return Math.sqrt(Math.sqrt(3*x*x+3));
		
		//detyra 3
//		return 2*x*(1-x);
		
		//detyra 5
		
		//a
//		return 20/21 - 2/x*x*x;
		//b
//		return 2/3 - 14/(x*x*x);
		//c
//		return Math.pow(21, 1/3);
		//d
//		return Math.pow(21/x,1/2.0);
	}
	
	
}
