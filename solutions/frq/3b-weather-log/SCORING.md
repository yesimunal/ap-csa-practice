# Scoring guideline – FRQ 3: Weather Log

Grade your answer **before** looking at the reference solution [`WeatherLog.java`](WeatherLog.java). Give yourself a point only if your code does exactly what the row describes. Small syntax slips (a missing semicolon) usually do not cost points on the AP exam; wrong logic does.

**Data Analysis with ArrayList (5 points)**

| Pt | Earned when the response… |
|---|---|
| 1 | traverses all readings in order |
| 1 | calls `getTemp()` and compares with `>` threshold |
| 1 | increases the current streak for warm readings and resets it to 0 otherwise |
| 1 | keeps track of the longest streak, **including a streak that ends at the last reading** |
| 1 | returns the correct value, including 0 when no reading qualifies |

Common mistakes: updating the best streak only when a streak ends (misses a streak at the end); using `>=`.
