package ushtrime;

public class fktorieli {

	public static void main(String[] args) {
		factorial(16);
		//e llogarite veq deri ne 16, se per ma shume ndodhe overflow

	}
	
	public static void factorial(int n) {
		if (n<0) {
			System.out.println("Please enter a positive number");
		}
		int i=1;
		int factorial=1;
		for(i=1; i<=n;i++) {
			factorial=factorial*i;
		}
		System.out.println(factorial);
	}

}
