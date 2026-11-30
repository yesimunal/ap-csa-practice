import java.util.ArrayList;

public class ListAlgos {

    public static void removeShort(ArrayList<String> words, int minLength) {
        for (int i = words.size() - 1; i >= 0; i--) {
            if (words.get(i).length() < minLength) {
                words.remove(i);
            }
        }
    }

    public static void insertSorted(ArrayList<Integer> sorted, int value) {
        int i = 0;
        while (i < sorted.size() && sorted.get(i) < value) {
            i++;
        }
        sorted.add(i, value);
    }

    public static ArrayList<String> removeDuplicates(ArrayList<String> list) {
        ArrayList<String> result = new ArrayList<String>();
        for (String s : list) {
            if (!result.contains(s)) {
                result.add(s);
            }
        }
        return result;
    }
}
