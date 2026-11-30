public class ShuttleSchedule {

    public static int toMinutes(String time) {
        int hours = Integer.parseInt(time.substring(0, 2));
        int minutes = Integer.parseInt(time.substring(3));
        return hours * 60 + minutes;
    }

    public static int minutesUntil(String now, String departure) {
        int wait = toMinutes(departure) - toMinutes(now);
        if (wait < 0) {
            wait += 24 * 60;
        }
        return wait;
    }
}
