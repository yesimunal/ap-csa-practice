public class LibraryBookTest {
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
        LibraryBook b = new LibraryBook("Dune", 2);
        check("new book available", "available", b.getStatus());
        check("checkOut Ece", true, b.checkOut("Ece"));
        check("checkOut again fails", false, b.checkOut("Mert"));
        b.passDay();
        b.passDay();
        check("status day 2", "Ece (day 2)", b.getStatus());
        check("not overdue at maxDays", false, b.isOverdue());
        b.passDay();
        check("overdue after maxDays", true, b.isOverdue());
        b.returnBook();
        check("available after return", "available", b.getStatus());
        check("returned book not overdue", false, b.isOverdue());
        b.passDay();
        check("checkOut Mert", true, b.checkOut("Mert"));
        check("day count reset", "Mert (day 0)", b.getStatus());

        System.out.println(failures == 0 ? "\nAll tests passed!" : "\n" + failures + " test(s) failed.");
        if (failures > 0) {
            System.exit(1);
        }
    }
}
