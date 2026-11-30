public class SeatingChart {
    private String[][] seats;

    public SeatingChart(String[][] seats) {
        this.seats = seats;
    }

    /** Precondition: size > 0 */
    public int findRowForGroup(int size) {
        for (int r = 0; r < seats.length; r++) {
            int run = 0;
            for (int c = 0; c < seats[r].length; c++) {
                if (seats[r][c] == null) {
                    run++;
                    if (run >= size) {
                        return r;
                    }
                } else {
                    run = 0;
                }
            }
        }
        return -1;
    }
}
