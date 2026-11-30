public class BankAccountTest {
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
        BankAccount a = new BankAccount("Ada", 100.0);
        check("owner", "Ada", a.getOwner());
        close("initial balance", 100.0, a.getBalance());
        a.deposit(50.0);
        close("deposit 50", 150.0, a.getBalance());
        a.deposit(-20.0);
        close("negative deposit ignored", 150.0, a.getBalance());
        check("withdraw 30 returns true", true, a.withdraw(30.0));
        close("balance after withdraw", 120.0, a.getBalance());
        check("withdraw too much returns false", false, a.withdraw(500.0));
        close("balance unchanged", 120.0, a.getBalance());
        check("withdraw negative returns false", false, a.withdraw(-5.0));

        System.out.println(failures == 0 ? "\nAll tests passed!" : "\n" + failures + " test(s) failed.");
        if (failures > 0) {
            System.exit(1);
        }
    }
}
