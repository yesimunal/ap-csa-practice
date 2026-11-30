# Scoring guideline – FRQ 4: Seating Chart

Grade your answer **before** looking at the reference solution [`SeatingChart.java`](SeatingChart.java). Give yourself a point only if your code does exactly what the row describes. Small syntax slips (a missing semicolon) usually do not cost points on the AP exam; wrong logic does.

**2D Array (6 points)**

| Pt | Earned when the response… |
|---|---|
| 1 | traverses rows in order from row 0 |
| 1 | traverses every column of a row with no out-of-bounds access |
| 1 | checks for empty seats with `== null` |
| 1 | counts **adjacent** empty seats, resetting the count at a taken seat and at the start of each row |
| 1 | returns the row index as soon as a row has enough adjacent seats |
| 1 | returns `-1` only after checking all rows |

Common mistakes: counting all empty seats in the row (not adjacent); not resetting the count for each row; returning `-1` inside the loop.
