package ushtrime;

public class klasa1 {
	 public static void main(String[] args) {

	        method(turn(1.2346));

	    }

	    public static String turn(double d) {
	        String s = Double.toString(d);
	        return s;

	    }

	    public static void method(String a) {
	        int f = (int) (a.charAt(a.length() - 1));
	        if (f >= 5) {
	            int c = (a.charAt(a.length() - 2) + 1);
	            a = a.substring(0, a.charAt(a.length() - 2)) + Integer.toString(c);
	            System.out.println(a);
	        } else if (f < 5) {
	            a = a.substring(0, (a.charAt(a.length() - 1)));
	            System.out.println(a);

	        }

	    }

}
