# Scoring guideline – FRQ 2: Library Book

Grade your answer **before** looking at the reference solution [`LibraryBook.java`](LibraryBook.java). Give yourself a point only if your code does exactly what the row describes. Small syntax slips (a missing semicolon) usually do not cost points on the AP exam; wrong logic does.

**Class Design (7 points)**

| Pt | Earned when the response… |
|---|---|
| 1 | declares the class with **private** instance variables to track title, loan period, borrower and days |
| 1 | constructor initializes all instance variables (book starts available) |
| 1 | `checkOut` lends only when available and returns the correct boolean |
| 1 | `passDay` increases the day count only while checked out |
| 1 | `isOverdue` uses **more than** `maxDays` and is `false` for an available book |
| 1 | `returnBook` resets borrower and day count |
| 1 | `getStatus` returns both formats exactly |

Common mistakes: using `>=` in `isOverdue`; counting days while the book is on the shelf; comparing Strings with `==` instead of checking for `null`.
