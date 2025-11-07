package ushtrime;
import java.util.ArrayList;

public class ushtrime_test {
	    
	    public static void main(String[] args) {
	        new ushtrime_test();
	    }
	    
	    public ushtrime_test() {
	        
	        ArrayList<Double> list = new ArrayList<>();
	        double resultA = functionA(Math.pow(7,1/5.0));
	        double resultB = functionB(Math.pow(7,1/5.0));
	        double resultC = functionC(Math.pow(7,1/5.0));
	        double resultD = functionD(Math.pow(7,1/5.0));
	        
	        if(resultA<1) {
	        list.add(resultA);
	        }
	        
	        if(resultB<1) {
	        list.add(resultB);
	        }
	        
	        if(resultC<1) {
	        list.add(resultC);
	        }
	        
	        if (resultD<1) {
	        list.add(resultD);
	        }
	        
	        list.sort(null);
	        System.out.println("Lista e radhitur sipas konvergjencave: "+list);
	    }
	    
	    public double functionA(double x) {
	        return -(Math.pow((x*x*x*x*x - x*x - 7),2) * (10*x*x*x*x*x - x*x + 35))/(x*x*x*x*x*x);
	    }
	    
	    public double functionB(double x) {
	        return -(3*x*x*x*x*x - x*x*x + 14)/(x*x*x);
	    }
	    
	    
	    public double functionC(double x) {
	        return 4*(x*x*x*x*x - 7)/(5*x*x*x*x*x);
	    }
	    
	    
	    public double functionD(double x) {
	        return 1-(5*x*x*x*x)/12;
	    }
	    
	}