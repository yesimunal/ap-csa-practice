import java.util.ArrayList;

public class ScoreStats {

    public static ArrayList<Integer> toList(int[] scores) {
        ArrayList<Integer> list = new ArrayList<Integer>();
        for (int s : scores) {
            list.add(s);
        }
        return list;
    }

    public static double average(ArrayList<Integer> scores) {
        int sum = 0;
        for (Integer s : scores) {
            sum += s;
        }
        return (double) sum / scores.size();
    }

    public static ArrayList<Integer> passing(ArrayList<Integer> scores, int cutoff) {
        ArrayList<Integer> result = new ArrayList<Integer>();
        for (int s : scores) {
            if (s >= cutoff) {
                result.add(s);
            }
        }
        return result;
    }

    public static void replaceAll(ArrayList<Integer> scores, int oldVal, int newVal) {
        for (int i = 0; i < scores.size(); i++) {
            if (scores.get(i) == oldVal) {
                scores.set(i, newVal);
            }
        }
    }
}
