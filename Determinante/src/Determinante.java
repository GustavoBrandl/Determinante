public class Determinante {

    public static double det(double[][] A) {
        int n = A.length;
        for (double[] r : A) if (r.length != n) throw new IllegalArgumentException("Matriz não é quadrada");
        return detRec(A);
    }

    private static double detRec(double[][] A) {
        int n = A.length;
        if (n == 1) return A[0][0];
        if (n == 2) return A[0][0]*A[1][1] - A[0][1]*A[1][0];
        if (n == 3) {
            double p1 = A[0][0]*A[1][1]*A[2][2];
            double p2 = A[0][1]*A[1][2]*A[2][0];
            double p3 = A[0][2]*A[1][0]*A[2][1];
            double m1 = A[0][2]*A[1][1]*A[2][0];
            double m2 = A[0][0]*A[1][2]*A[2][1];
            double m3 = A[0][1]*A[1][0]*A[2][2];
            return (p1 + p2 + p3) - (m1 + m2 + m3);
        }

        int bestIdx = -1, bestIsRow = 1, maxZeros = -1;
        for (int i = 0; i < n; i++) {
            int z = 0;
            for (int j = 0; j < n; j++) if (A[i][j] == 0.0) z++;
            if (z > maxZeros) { maxZeros = z; bestIdx = i; bestIsRow = 1; }
        }
        for (int j = 0; j < n; j++) {
            int z = 0;
            for (int i = 0; i < n; i++) if (A[i][j] == 0.0) z++;
            if (z > maxZeros) { maxZeros = z; bestIdx = j; bestIsRow = 0; }
        }

        double sum = 0.0;
        if (bestIsRow == 1) {
            boolean allZero = true;
            for (int j = 0; j < n; j++) if (A[bestIdx][j] != 0.0) { allZero = false; break; }
            if (allZero) return 0.0;
            for (int j = 0; j < n; j++) {
                double a = A[bestIdx][j];
                if (a == 0.0) continue;
                double[][] M = minor(A, bestIdx, j);
                double sign = (((bestIdx + j) & 1) == 0) ? 1.0 : -1.0;
                sum += sign * a * detRec(M);
            }
        } else {
            boolean allZero = true;
            for (int i = 0; i < n; i++) if (A[i][bestIdx] != 0.0) { allZero = false; break; }
            if (allZero) return 0.0;
            for (int i = 0; i < n; i++) {
                double a = A[i][bestIdx];
                if (a == 0.0) continue;
                double[][] M = minor(A, i, bestIdx);
                double sign = (((i + bestIdx) & 1) == 0) ? 1.0 : -1.0;
                sum += sign * a * detRec(M);
            }
        }
        return sum;
    }

    private static double[][] minor(double[][] A, int r, int c) {
        int n = A.length;
        double[][] M = new double[n - 1][n - 1];
        for (int i = 0, mi = 0; i < n; i++) {
            if (i == r) continue;
            for (int j = 0, mj = 0; j < n; j++) {
                if (j == c) continue;
                M[mi][mj++] = A[i][j];
            }
            mi++;
        }
        return M;
    }

    public static void main(String[] args) {
    	double[][] A = {
    		    {2, 0, 1, 0, 3, 0, 4, 1},
    		    {0, 1, 2, 3, 0, 4, 0, 2},
    		    {3, 0, 1, 2, 1, 0, 0, 1},
    		    {0, 4, 0, 1, 2, 3, 1, 0},
    		    {1, 0, 2, 0, 4, 0, 3, 1},
    		    {0, 3, 1, 2, 0, 1, 4, 0},
    		    {2, 0, 0, 1, 3, 0, 1, 4},
    		    {1, 2, 3, 0, 0, 2, 0, 1}
    		};
        System.out.println(det(A));
    }
}
