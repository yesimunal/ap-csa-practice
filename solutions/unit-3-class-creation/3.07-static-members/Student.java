public class Student {

    private static int count = 0;
    private String name;
    private int id;

    public Student(String name) {
        count++;
        this.name = name;
        id = 1000 + count;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public static int getCount() {
        return count;
    }

    public static void resetCount() {
        count = 0;
    }
}
