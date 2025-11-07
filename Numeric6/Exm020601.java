package numeric6;
/**

 * <p>File: Exm020601.java</p>
 * <p>Title: Numerical methods</p>
 * <p>Description: Course on numerical analysis</p>
 * <p>Date: February 2012</p>
 * @author Faton M. Berisha
 * @version 7.0.0
 */

import numeric.*;

public class Exm020601 {

	public static void main(String[] args) {
		double[] coeff = {-4, 3, -3, 0, 2};
		AlgebraicPolynomial p = new AlgebraicPolynomial(coeff);
		
		System.out.print("Polinomi i Horner-it: ");
		double x0 = -2;
		AlgebraicPolynomial q = p.horner(x0);
		for (int i = p.deg() - 1; i >= 0; i--) {
			System.out.print(q.getCoefficient(i) + " ");
		}
		System.out.println();
		
		System.out.println("P(x0) = " + p.value(-2));
		System.out.println("P\'(x0) = " + p.derivative(-2));
	}

}
