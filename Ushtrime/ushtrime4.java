package ushtrime;

public class ushtrime4 {

	public static void main(String[] args) {
		ushtrime4 a = new ushtrime4();
		double bottom = a.findBottom(Math.sqrt(2));
		double top = a.findTop(Math.sqrt(2));
		System.out.println("Numri : "+bottom);
		System.out.println("Numri : "+top);
		
		System.out.println();
		System.out.println("p* element ("+bottom+","+top+")");
		
		
	}
	
	public double findBottom(double p) {
		return (p - Math.abs(p) * Math.pow(10, -4));

	}
	
	public double findTop(double p) {
		return Math.abs(p) * Math.pow(10,-4) + p;

	}
	
}
