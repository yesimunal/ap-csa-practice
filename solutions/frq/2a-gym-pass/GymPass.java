public class GymPass {
    private String name;
    private int remaining;
    private int checkIns;

    public GymPass(String name, int visits) {
        this.name = name;
        remaining = visits;
        checkIns = 0;
    }

    public boolean checkIn() {
        if (remaining > 0) {
            remaining--;
            checkIns++;
            return true;
        }
        return false;
    }

    public void addVisits(int n) {
        remaining += n;
    }

    public int getRemaining() {
        return remaining;
    }

    public int getTotalCheckIns() {
        return checkIns;
    }

    public String toString() {
        return name + ": " + remaining;
    }
}
