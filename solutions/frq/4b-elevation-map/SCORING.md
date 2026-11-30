# Scoring guideline – FRQ 4: Elevation Map

Grade your answer **before** looking at the reference solution [`ElevationMap.java`](ElevationMap.java). Give yourself a point only if your code does exactly what the row describes. Small syntax slips (a missing semicolon) usually do not cost points on the AP exam; wrong logic does.

**Part (a) – `isPeak` (4 points)**

| Pt | Earned when the response… |
|---|---|
| 1 | accesses the cell's height with `heights[row][col]` |
| 1 | checks the up and down neighbors only when they exist |
| 1 | checks the left and right neighbors only when they exist |
| 1 | returns `true` only if the cell is strictly greater than every existing neighbor |

**Part (b) – `countPeaks` (2 points)**

| Pt | Earned when the response… |
|---|---|
| 1 | traverses every cell of the 2D array |
| 1 | calls `isPeak` for each cell and returns the count |

Common mistakes: `ArrayIndexOutOfBoundsException` at the edges; using `>=` (equal neighbors are not peaks); using `heights.length` for the number of columns.
