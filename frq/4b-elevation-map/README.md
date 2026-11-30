# FRQ 4 practice – Elevation Map

**Question type:** 2D Array · **Suggested time:** 22 minutes

## How to practice

1. Set a timer for 22 minutes (the real exam gives 90 minutes for 4 FRQs).
2. Write your answer in `ElevationMap.java` **without compiling or running it**. On the real exam you type your code in the Bluebook app and cannot run it.
3. When time is up, grade yourself with the scoring guideline in [`solutions/frq/4b-elevation-map/SCORING.md`](../../solutions/frq/4b-elevation-map/SCORING.md).
4. Only then compile and run the tests: `javac *.java` then `java ElevationMapTest`.

---

An `ElevationMap` stores the height of each point of a rectangular area in a 2D array of `int`s.

**(a)** Write `isPeak`. A cell is a **peak** if its height is **strictly greater** than every neighbor directly above, below, left and right of it **that exists** (cells on the edges have fewer neighbors).

**(b)** Write `countPeaks`, which returns the number of peaks in the map. You must call `isPeak` appropriately.

Example `heights`:

|  | col 0 | col 1 | col 2 | col 3 |
|---|---|---|---|---|
| row 0 | 1 | 2 | 1 | 5 |
| row 1 | 3 | 9 | 2 | 4 |
| row 2 | 1 | 2 | 8 | 3 |

| Call | Returns | Why |
|---|---|---|
| `isPeak(1, 1)` | `true` | 9 > 2, 2, 3, 2 |
| `isPeak(0, 3)` | `true` | 5 > 1 (left), 4 (below) |
| `isPeak(0, 1)` | `false` | 9 below is higher |
| `isPeak(1, 0)` | `false` | 9 to the right is higher |
| `countPeaks()` | `3` | (1, 1), (0, 3), (2, 2) |

```java
public boolean isPeak(int row, int col)
public int countPeaks()
```
