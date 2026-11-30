public class ElevationMap {
    private int[][] heights;

    public ElevationMap(int[][] heights) {
        this.heights = heights;
    }

    public boolean isPeak(int row, int col) {
        int h = heights[row][col];
        if (row > 0 && heights[row - 1][col] >= h) {
            return false;
        }
        if (row < heights.length - 1 && heights[row + 1][col] >= h) {
            return false;
        }
        if (col > 0 && heights[row][col - 1] >= h) {
            return false;
        }
        if (col < heights[0].length - 1 && heights[row][col + 1] >= h) {
            return false;
        }
        return true;
    }

    public int countPeaks() {
        int count = 0;
        for (int r = 0; r < heights.length; r++) {
            for (int c = 0; c < heights[0].length; c++) {
                if (isPeak(r, c)) {
                    count++;
                }
            }
        }
        return count;
    }
}
