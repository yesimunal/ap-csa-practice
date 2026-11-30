# FRQ 4 practice – Seating Chart

**Question type:** 2D Array · **Suggested time:** 22 minutes

## How to practice

1. Set a timer for 22 minutes (the real exam gives 90 minutes for 4 FRQs).
2. Write your answer in `SeatingChart.java` **without compiling or running it**. On the real exam you type your code in the Bluebook app and cannot run it.
3. When time is up, grade yourself with the scoring guideline in [`solutions/frq/4a-seating-chart/SCORING.md`](../../solutions/frq/4a-seating-chart/SCORING.md).
4. Only then compile and run the tests: `javac *.java` then `java SeatingChartTest`.

---

A theater stores its seats in a 2D array of Strings. An empty seat is `null`; a taken seat holds the guest's name.

Write the `SeatingChart` method `findRowForGroup`. It returns the index of the **first row** (lowest index) that has at least `size` **adjacent** empty seats in that row. If no row has room, it returns `-1`.

Example `seats` (`.` means `null`):

|  | col 0 | col 1 | col 2 | col 3 | col 4 |
|---|---|---|---|---|---|
| row 0 | "Ali" | . | "Ece" | . | . |
| row 1 | . | . | . | "Can" | "Su" |
| row 2 | . | "Ada" | . | . | . |

| Call | Returns |
|---|---|
| `findRowForGroup(2)` | `0` (columns 3–4) |
| `findRowForGroup(3)` | `1` (columns 0–2) |
| `findRowForGroup(4)` | `-1` |

```java
public int findRowForGroup(int size)
```
