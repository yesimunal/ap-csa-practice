public class StudentTest {
    static int failures = 0;

    static void check(String name, Object expected, Object actual) {
        if (expected == null ? actual == null : expected.equals(actual)) {
            System.out.println("PASS  " + name);
        } else {
            System.out.println("FAIL  " + name + "   expected: " + expected + "   got: " + actual);
            failures++;
        }
    }

    static void close(String name, double expected, double actual) {
        check(name, true, Math.abs(expected - actual) < 0.001);
        if (Math.abs(expected - actual) >= 0.001) {
            System.out.println("      expected about " + expected + " but got " + actual);
        }
    }

    public static void main(String[] args) throws Exception {
        Student.resetCount();
        check("count starts at 0", 0, Student.getCount());
        Student a = new Student("Ali");
        Student b = new Student("Ece");
        Student c = new Student("Can");
        check("count is 3", 3, Student.getCount());
        check("first id", 1001, a.getId());
        check("third id", 1003, c.getId());
        check("name", "Ece", b.getName());
        Student.resetCount();
        check("reset count", 0, Student.getCount());
        check("id after reset", 1001, new Student("Deniz").getId());

        System.out.println(failures == 0 ? "\nAll tests passed!" : "\n" + failures + " test(s) failed.");
        if (failures > 0) {
            System.exit(1);
        }
    }
}
