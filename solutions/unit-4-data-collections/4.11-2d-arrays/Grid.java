public class Grid {

    public static int rowSum(int[][] g, int row) {
        int sum = 0;
        for (int c = 0; c < g[row].length; c++) {
            sum += g[row][c];
        }
        return sum;
    }

    public static int colSum(int[][] g, int col) {
        int sum = 0;
        for (int r = 0; r < g.length; r++) {
            sum += g[r][col];
        }
        return sum;
    }

    public static int count(int[][] g, int target) {
        int count = 0;
        for (int[] row : g) {
            for (int v : row) {
                if (v == target) {
                    count++;
                }
            }
        }
        return count;
    }

    public static int diagonalSum(int[][] g) {
        int sum = 0;
        for (int i = 0; i < g.length; i++) {
            sum += g[i][i];
        }
        return sum;
    }

    public static int[][] transpose(int[][] g) {
        int[][] t = new int[g[0].length][g.length];
        for (int r = 0; r < g.length; r++) {
            for (int c = 0; c < g[0].length; c++) {
                t[c][r] = g[r][c];
            }
        }
        return t;
    }
}
