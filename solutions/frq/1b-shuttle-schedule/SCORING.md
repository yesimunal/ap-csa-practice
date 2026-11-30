# Scoring guideline – FRQ 1: Shuttle Schedule

Grade your answer **before** looking at the reference solution [`ShuttleSchedule.java`](ShuttleSchedule.java). Give yourself a point only if your code does exactly what the row describes. Small syntax slips (a missing semicolon) usually do not cost points on the AP exam; wrong logic does.

**Part (a) – `toMinutes` (3 points)**

| Pt | Earned when the response… |
|---|---|
| 1 | extracts the hour part with `substring(0, 2)` |
| 1 | extracts the minute part with `substring(3)` or `substring(3, 5)` |
| 1 | converts with `Integer.parseInt` and returns `hours * 60 + minutes` |

**Part (b) – `minutesUntil` (3 points)**

| Pt | Earned when the response… |
|---|---|
| 1 | calls `toMinutes` for both times |
| 1 | computes the difference |
| 1 | adds 1440 (24 × 60) when the departure is earlier, and returns the result |

Common mistakes: `substring(2)` includes the colon; forgetting the "next day" case.
