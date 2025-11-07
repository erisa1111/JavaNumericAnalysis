package numeric6;
public class Exm010202 {
	public static void main (String[] args) {
		double exact = 0.3000E1;
		double approx = 0.3100E1;
		System.out.print("Gabimi absolut: ");
		System.out.println(Math.abs((exact-approx)));
		System.out.print("Gabimi relativ: ");
		System.out.println(Math.abs((exact-approx)/exact));

		exact = 0.3000E-3;
		approx = 0.3100E-3;
		System.out.print("Gabimi absolut: ");
		System.out.println(Math.abs((exact-approx)));
		System.out.print("Gabimi relativ: ");
		System.out.println(Math.abs((exact-approx)/exact));

		exact = 0.3000E4;
		approx = 0.3100E4;
		System.out.print("Gabimi absolut: ");
		System.out.println(Math.abs((exact-approx)));
		System.out.print("Gabimi relativ: ");
		System.out.println(Math.abs((exact-approx)/exact));
	}
}
