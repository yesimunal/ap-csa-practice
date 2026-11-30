# Scoring guideline – FRQ 2: Gym Pass

Grade your answer **before** looking at the reference solution [`GymPass.java`](GymPass.java). Give yourself a point only if your code does exactly what the row describes. Small syntax slips (a missing semicolon) usually do not cost points on the AP exam; wrong logic does.

**Class Design (7 points)**

| Pt | Earned when the response… |
|---|---|
| 1 | declares `public class GymPass` and **private** instance variables for name, remaining visits and check-in count |
| 1 | constructor with `(String, int)` parameters initializes all instance variables |
| 1 | `checkIn` header correct; decreases remaining and increases check-ins only when visits remain |
| 1 | `checkIn` returns `true`/`false` correctly |
| 1 | `addVisits` updates remaining visits |
| 1 | `getRemaining` and `getTotalCheckIns` return the right values |
| 1 | `toString` returns the exact format `"name: remaining"` |

Common mistakes: public instance variables; counting failed check-ins; forgetting to initialize the counter; printing in `toString` instead of returning.
