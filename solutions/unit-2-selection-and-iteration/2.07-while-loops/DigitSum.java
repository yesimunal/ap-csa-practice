public class DigitSum {

    /** Precondition: n >= 0 */
    public static int digitSum(int n) {
        int sum = 0;
        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }
        return sum;
    }

    /** Precondition: n >= 0 */
    public static int countEvenDigits(int n) {
        if (n == 0) {
            return 1;
        }
        int count = 0;
        while (n > 0) {
            if (n % 10 % 2 == 0) {
                count++;
            }
            n /= 10;
        }
        return count;
    }

    /** Precondition: n >= 0 */
    public static int reverseDigits(int n) {
        int result = 0;
        while (n > 0) {
            result = result * 10 + n % 10;
            n /= 10;
        }
        return result;
    }
}
