import java.util.ArrayList;

public class WeatherLog {
    private ArrayList<Reading> readings;

    public WeatherLog(ArrayList<Reading> readings) {
        this.readings = readings;
    }

    public int longestWarmStreak(double threshold) {
        int best = 0;
        int current = 0;
        for (Reading r : readings) {
            if (r.getTemp() > threshold) {
                current++;
                if (current > best) {
                    best = current;
                }
            } else {
                current = 0;
            }
        }
        return best;
    }
}
