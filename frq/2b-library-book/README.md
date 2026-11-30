# FRQ 2 practice – Library Book

**Question type:** Class Design · **Suggested time:** 22 minutes

## How to practice

1. Set a timer for 22 minutes (the real exam gives 90 minutes for 4 FRQs).
2. Write your answer in `LibraryBook.java` **without compiling or running it**. On the real exam you type your code in the Bluebook app and cannot run it.
3. When time is up, grade yourself with the scoring guideline in [`solutions/frq/2b-library-book/SCORING.md`](../../solutions/frq/2b-library-book/SCORING.md).
4. Only then compile and run the tests: `javac *.java` then `java LibraryBookTest`.

---

A school library tracks each book. Write the complete `LibraryBook` class.

- The constructor takes the title and the loan period in days (`maxDays`). A new book is available.
- `checkOut(String borrower)` lends the book. Returns `true` if it was available; returns `false` and changes nothing if it is already checked out.
- `passDay()` moves time forward one day. If the book is checked out, the number of days it has been borrowed increases by 1.
- `isOverdue()` returns `true` if the book is checked out and has been borrowed for **more than** `maxDays` days.
- `returnBook()` makes the book available again and resets the day count.
- `getStatus()` returns `"available"` if the book is available, otherwise the borrower's name followed by `" (day N)"`, e.g. `"Ece (day 3)"`.

| Statement | Return value |
|---|---|
| `LibraryBook b = new LibraryBook("Dune", 2);` | |
| `b.getStatus();` | `"available"` |
| `b.checkOut("Ece");` | `true` |
| `b.checkOut("Mert");` | `false` |
| `b.passDay(); b.passDay();` | |
| `b.getStatus();` | `"Ece (day 2)"` |
| `b.isOverdue();` | `false` |
| `b.passDay();` | |
| `b.isOverdue();` | `true` |
| `b.returnBook();` | |
| `b.getStatus();` | `"available"` |
| `b.passDay();` | (no change, book is not checked out) |
| `b.checkOut("Mert");` | `true` |
| `b.getStatus();` | `"Mert (day 0)"` |
