package ushtrime;

public class cungimi {

	public static void main(String[] args) {
		int[] array= {1,2,3,4,3,7,9,5,6};
		System.out.println(rrumbullakimi(array));

	}
	
	public static String peraferimi(Double a) {
		double myDouble = a;
		String doubleAsString = Double.toString(myDouble);
		return doubleAsString;
	}
	
	public static double rezultati( String b) {
		//double number=0;
		//String d="";
		//char lastCharacter = b.charAt(b.length() - 1);
		/**if(Double.valueOf(lastCharacter)<5.0) {
		     //b=b.substring(0,-2);
		     number = Double.valueOf(b);
		     
		}*/
		/**else {
			int c=b.charAt(b.length() - 2)+1;
		}*/
		//number = Double.valueOf(d);
		//return  number;
		
		
		/**else if(Double.valueOf(lastCharacter)<5.0) {
            b = b.substring(0, b.length() - 1);
            double number1 = Double.valueOf(b);
            System.out.println("elsee=" +number1);
            }*/
		
		 double number = 0;

		    if (b.length() > 1) {
		        char lastCharacter = b.charAt(b.length() - 1);
		        System.out.println(b);
		        if (Double.valueOf(lastCharacter) >= 5.0) {
		            // Remove the last character and convert the modified string to a double.
		        	
		            b = b.substring(0, b.length() - 1);
		            number = Double.valueOf(b);
		            lastCharacter=b.charAt(b.length() - 1);
		            lastCharacter++;
		            //System.out.println("this is the increased value ="+lastCharacter);
		            System.out.println(b.substring(0, b.length() - 1)+lastCharacter);
		            //rezultati(b);
		            
		            if(Double.valueOf(lastCharacter)<5.0) {
		            //b = b.substring(0, b.length() - 1);
		            double number1 = Double.valueOf(b);
		            System.out.println("elsee=" +number1);
		            rezultati(b);
		        }
		       }
		        //rezultati(b);
		    }
		return number;
	}
	
       
	
	
	public static double rrumbullakimi( int [] a) {
		int i;
		int b;
		
		//System.out.println(a.length);
		//System.out.println(a[a.length-1]);
		//System.out.println(a[0]);
		for(i=0;i<a.length;i++) {
			if (a[a.length-(i+1)]>=5) {
				//System.out.println("hello");
				a[a.length-(i+1)]=0;
				a[a.length-(i+2)]=a[a.length-(i+2)]+1;
				rrumbullakimi(a);
			}
			else {
				System.out.println("not greater than 5");
			}
		//rrumbullakimi(a);
		}
		return 2;
	}
	public static double cungimi(int[] a) {
		return 1;
	}
	
	public static double errori_absolut(double x, double y) {

		double rezultati;
		rezultati=Math.abs(x-y);
		System.out.println("vlera e gabimit absolut |r-r*| eshte: "+rezultati);
		return rezultati;
	}

	public static double errori_relativ(double x, double y) {
		double rezultati;
		rezultati= Math.abs(x-y)/x;
		System.out.println("vlera e gabimit relativ |r-r*|/r eshte: "+rezultati);
	    return rezultati;
	}
}
