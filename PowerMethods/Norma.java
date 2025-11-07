
public class Norma {

	public static void main(String[] args) {
		double[] varg = {3, -4, 0, 3.0 / 2};
		System.out.println(normaInfinit(varg));
		System.out.println(normaDy(varg));
		System.out.println(normaNje(varg));
		System.out.println(jobarazimi(varg));
	}

	protected static double normaDy(double[] v) {
		double result = 0;
		for (int i = 0; i < v.length; i++) {
			result += v[i] * v[i];
		}
		result = Math.sqrt(result);
		return result;
	}

	private static double normaNje(double[] v) {
		double result = 0;
		for (int i = 0; i < v.length; i++) {
			result += Math.abs(v[i]);
		}
		return result;
	}

	protected static double normaInfinit(double[] v) {
		double max = Math.abs(v[0]);
		for (int i = 0; i < v.length; i++) {
			if (Math.abs(v[i]) > max) {
				max = Math.abs(v[i]);
			}
		}
		return max;
	}

	private static boolean jobarazimi(double[] v) {
		double inf = normaInfinit(v);
		double dy = normaDy(v);
		int n = v.length;
		return (inf <= dy) && (dy <= Math.sqrt(n) * inf);
	}
}