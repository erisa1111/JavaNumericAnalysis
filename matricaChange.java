package analize2;

public class matricaChange {

    double[] pjes = {1,-1};

    public static void main(String[] args) {
        new matricaChange();
    }

    public matricaChange() {

        String[][] iMat = {
                {"i","r","r"},
                {"r","i","r"},
                {"r","r","i"},
        };

        double[][] mat = {
                {-Math.sqrt(3),0,2},
                {0,-Math.sqrt(3),-1},
                {-1,1,-Math.sqrt(3)},
        };

        double[][] done = matrica3To6(mat,iMat);

        printMatric(done);

    }

    public void printMatric(double[][] mat) {
        for(int i =0;i<mat.length;i++) {
            for(int j =0;j<mat[i].length;j++) {
                System.out.print(mat[i][j]+" ");
            }
            System.out.println();
        }
    }

    public double[][] matrica3To6(double[][] mat, String[][] iMxat) {
        double[][] res = new double[6][6];

        for (int i = 0; i < res.length; i++) {
            int x = i / 2;
            for (int j = 0; j < res[i].length; j += 2) {
                int y = j / 2;

                if (i % 2 == 0) {
                    if (iMxat[x][y].equals("r")) {
                        res[i][j] = mat[x][y] * pjes[0];
                        res[i][j + 1] = 0;
                    } else {
                        res[i][j] = 0;
                        res[i][j + 1] = mat[x][y] * pjes[1];
                    }
                } else {
                    if (iMxat[x][y].equals("i")) {
                        res[i][j] = mat[x][y] * pjes[0];
                        res[i][j + 1] = 0;
                    } else {
                        res[i][j] = 0;
                        res[i][j + 1] = mat[x][y] * pjes[0];
                    }
                }
            }
        }

        return res;
    }
}