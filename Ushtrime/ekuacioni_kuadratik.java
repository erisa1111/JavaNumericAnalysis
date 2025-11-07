package ushtrime;

public class ekuacioni_kuadratik {

	public static void main(String[] args) {
		   // Example usage:
        kuadratik(1, 3, 5);
    }

    public static void kuadratik(double a, double b, double c) {
        double x1;
        double x2;
        double D;
        //step1
        if (a == 0) {
            if (b == 0) {
                System.out.println("Nuk ka zgjidhje");
            } else {
            	//set
                x1 = (-c) / b;
                System.out.println("Nje zgjidhje: " + x1);
            }
        } 
            //step2
            D = (b * b) - (4 * a * c);
            
            //step3
            if (D == 0) {
            	//set
                x1 = (-b) / (2 * a);
                System.out.println("Zgjidhje e dyfisht: " + x1);
            } 
            //step4
            if (D < 0) {
            	//set
                double realPart = -b / (2 * a);
                double imaginaryPart = Math.sqrt(-D) / (2 * a);
                System.out.println("Rrenje komplekse te konjuguara: x1=" + realPart + "+" + imaginaryPart + "i" +
                        "  x2=" + realPart + "-" + imaginaryPart + "i");
            } 
            //step5
            if(D>0){
            	//set
                x1 = (-b + Math.sqrt(D)) / (2 * a);
                x2 = (-b - Math.sqrt(D)) / (2 * a);
                //step6-output
                System.out.println("Zgjidhjet jane: x1=" + x1 + "  x2=" + x2);
            }
        
    }
}