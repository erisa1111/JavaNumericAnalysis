package ushtrime;

public class ushtrime_binar {
	public static void main(String[] args) {

		int[] a = { 1, 0, 0, 0, 0, 0, 0, 1, 0, 1, 0 };

		int[] b = { 1, 0, 0, 1, 0, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
				0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		System.out.println(karakterisitka(a));
		System.out.println(mantissa(b));
		int c = karakterisitka(a);
		double f = mantissa(b);
		System.out.println((int) formula(-1, c, f));
	}
	public static int karakterisitka(int[] a) {
		int fuqia = 10;
		int rezultati = 0;
		int rezultati_fund = 0;
		for (int i = 0; i < 11; i++) {
			rezultati = (int) (a[i] * Math.pow(2, fuqia--));
			rezultati_fund = rezultati_fund + rezultati;
		}
		return rezultati_fund;
	}
	public static double mantissa(int[] a) {
		int fuqia = 1;
		double rezultati = 0;
		double rezultati_fund = 0;
		for (int i = 0; i < 52; i++) {
			rezultati = a[i] / (Math.pow(2, fuqia++));
			rezultati_fund = rezultati_fund + rezultati;
		}
		return rezultati_fund;
	}
	public static double formula(int s, int c, double f) {
		double rezultati = Math.pow(-1, s) * (1 + f) * Math.pow(2, c - 1023);
		return rezultati;
    }   
}
