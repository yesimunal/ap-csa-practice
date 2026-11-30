public class WordGame {

    public static int scoreWord(String word) {
        int score = 0;
        for (int i = 0; i < word.length(); i++) {
            String letter = word.substring(i, i + 1);
            if ("aeiou".indexOf(letter) >= 0) {
                score += 1;
            } else {
                score += 2;
            }
        }
        if (word.length() >= 7) {
            score += 5;
        }
        return score;
    }

    public static int countHighScoring(String sentence, int min) {
        int count = 0;
        String rest = sentence;
        int space = rest.indexOf(" ");
        while (space >= 0) {
            if (scoreWord(rest.substring(0, space)) >= min) {
                count++;
            }
            rest = rest.substring(space + 1);
            space = rest.indexOf(" ");
        }
        if (scoreWord(rest) >= min) {
            count++;
        }
        return count;
    }
}
