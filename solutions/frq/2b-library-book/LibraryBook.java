public class LibraryBook {
    private String title;
    private int maxDays;
    private String borrower;
    private int days;

    public LibraryBook(String title, int maxDays) {
        this.title = title;
        this.maxDays = maxDays;
        borrower = null;
        days = 0;
    }

    public boolean checkOut(String borrower) {
        if (this.borrower != null) {
            return false;
        }
        this.borrower = borrower;
        days = 0;
        return true;
    }

    public void passDay() {
        if (borrower != null) {
            days++;
        }
    }

    public boolean isOverdue() {
        return borrower != null && days > maxDays;
    }

    public void returnBook() {
        borrower = null;
        days = 0;
    }

    public String getStatus() {
        if (borrower == null) {
            return "available";
        }
        return borrower + " (day " + days + ")";
    }
}
