package ushtrime;

public class Gauss1 {

    public static void main(String[] args) {
        int n = 3; // Number of unknowns/equations
//        double[][] A = { { 0.003000, 59.14, 59.17 },
//                        { 5.291, -6.130, 46.78 }};

       /*double[][] A = { {2, 1, 3,10 }, 
                           { 15, 2, 5},
                         {1,3,1,3}};*/
            /*double[][] A = { {1, 1, 1,25 }, 
                                { 5, 3, 2,0},
                                 {0,1,-1,6}};*/
        double[][] A = {  {1, 1, -1, 1}, 
                          {1, 1, 4, 2},
                          {2, -1, 2, 3}};
      /*double[][] A = { {1, -1, 2,-1,-8 }, 
                        { 2, -2, 3,-3,-20},
                              {1,1,1,0,-2},
                              {1,-1,4,3,4}};*/
        /*double[][] A = {  {58.9, 0.03, 59.2}, 
                            {-6.10, 5.31, 47.0}};*/
        double[] solution = solveLinearSystem(n, A);
        if (solution != null) {
            System.out.println("Solution:");
            for (int i = 0; i < n; i++) {
                System.out.println("x" + (i + 1) + " = " + solution[i]);
            }
        } else {
            System.out.println("No unique solution exists.");
        }
    }

    public static double[] solveLinearSystem(int n, double[][] A) {
        // Check if the linear system is n x n
        if (A.length != n || A[0].length != n +1) {
            System.out.println("The linear system should be of n x n!");
            System.exit(0);
        }
        //A ka 0...n-1 indekse per rreshta
        //A ka 0...n indekse per kolona
        //S1
        int[] NROW = new int[n];
        // Initialize NROW array
        for (int i = 0; i < n; i++) {
            NROW[i] = i;
        } //NROW ka 0...n-1 indekse dhe vlera

        System.out.print("[ ");
        for (int u = 0; u < n; u++) {
        	for(int e = 0;e<n+1;e++) {
                System.out.print(A[NROW[u]][e]+"  ");
        	}
            if(u==n-1) {
                System.out.println("]");
            }
            else {
                System.out.println();
            }
        }
        System.out.println();
        //S2
        //per te gjithe rreshtat perveq te fundit, pra iterojme nga rreshti 0 deri n-2
        for (int i = 0; i < n - 1; i++) {
        	//S3 
            int pivotRow = findPivotRow(i, n, A, NROW);
            //S4
            if (A[NROW[pivotRow]][i] == 0) {
                System.out.println("No unique solution exists.");
                System.exit(0);
            }

            //S5
            //nese rreshti i nuk eshte njejte me pivotin atehere nderrojme vendet
            if (NROW[i] != NROW[pivotRow]) {
                swapRows(NROW, i, pivotRow);
                System.out.print("[ ");
                for (int u = 0; u < n; u++) {
                	for(int e = 0;e<n+1;e++) {
                        System.out.print(A[NROW[u]][e]+"  ");
                	}
                    if(u==n-1) {
                        System.out.println("]");
                    }
                    else {
                        System.out.println();
                    }
                }
                System.out.println();
            }
            //S6
            //per rreshtat pas rreshtit pivot deri te rreshti i fundit
            for (int j = i + 1; j < n; j++) {
            	//S7 
            	//elementi nje rresht me posht pjeston elementin  pivot
                double m = A[NROW[j]][i] / A[NROW[i]][i];
                //S8
                //rreshtet me poshte pivotit zevendesohen me zbritjen
                //e (shumezimit te rreshtit pivot me m) nga rreshti perkates
                for (int k = i; k <= n; k++) {
                    A[NROW[j]][k] -= m * A[NROW[i]][k];
                }
                System.out.print("[  ");
                for (int u = 0; u < n; u++) {
                	for(int e = 0;e<n+1;e++) {
                        System.out.print(A[NROW[u]][e]+"  ");
                	}
                    if(u==n-1) {
                        System.out.println("]");
                    }
                    else {
                        System.out.println();
                    }
                }
                System.out.println();
            }
        }
        //S9
        //nese elementi ne rreshtin e fundit dhe kolonen e parafundit eshte 0

        if (A[NROW[n - 1]][n - 1] == 0) {
            System.out.println("No unique solution exists.");
            System.exit(0);
        }
        //n zgjidhjet
        double[] solution = new double[n];
        //S10
        //zgjidhja e x ne rreshtin e fundit
        solution[n - 1] = A[NROW[n - 1]][n] / A[NROW[n - 1]][n - 1];
        //zgjidjet x nga rreshti i parafundit deri te i pari
        for (int i = n - 2; i >= 0; i--) {
            double sum = A[NROW[i]][n];
            //zgjidhjet nga rreshtat me heret
            for (int j = i + 1; j < n; j++) {
                sum -= A[NROW[i]][j] * solution[j];
            }
            solution[i] = sum / A[NROW[i]][i];
        }
        return solution;
    }
    private static int findPivotRow(int i, int n, double[][] A, int[] NROW) {
    	//rreshti dhe kolona ku jemi momentalisht
        int pivotRow = i;
        //gjejme me te madhin element nga rreshta te ndryshem/kolona e njejte
        //per p me te vogel e tille qe i <= p <= n-1
        for (int p = i ; p < n; p++) {
            if (Math.abs(A[NROW[p]][i]) > Math.abs(A[NROW[pivotRow]][i])) {
                pivotRow = p;
            }
        }
        //kthehet rreshti pivot
        return pivotRow;
    }
    private static void swapRows(int[] NROW, int i, int p) {
        int temp = NROW[i];
        NROW[i] = NROW[p];
        NROW[p] = temp;
    }
}