import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class FileStats {

    public static int countLines(String fileName) throws IOException {
        Scanner in = new Scanner(new File(fileName));
        int count = 0;
        while (in.hasNextLine()) {
            in.nextLine();
            count++;
        }
        in.close();
        return count;
    }

    public static int sumNumbers(String fileName) throws IOException {
        Scanner in = new Scanner(new File(fileName));
        int sum = 0;
        while (in.hasNextInt()) {
            sum += in.nextInt();
        }
        in.close();
        return sum;
    }

    public static String longestWord(String fileName) throws IOException {
        Scanner in = new Scanner(new File(fileName));
        String longest = "";
        while (in.hasNext()) {
            String w = in.next();
            if (w.length() > longest.length()) {
                longest = w;
            }
        }
        in.close();
        return longest;
    }
}
