# Scoring guideline – FRQ 1: Word Game

Grade your answer **before** looking at the reference solution [`WordGame.java`](WordGame.java). Give yourself a point only if your code does exactly what the row describes. Small syntax slips (a missing semicolon) usually do not cost points on the AP exam; wrong logic does.

**Part (a) – `scoreWord` (4 points)**

| Pt | Earned when the response… |
|---|---|
| 1 | traverses every letter of `word` with no out-of-bounds access |
| 1 | correctly identifies vowels vs. other letters (e.g. with `indexOf` or `equals`) |
| 1 | adds 1 or 2 points per letter correctly |
| 1 | adds the 5-point bonus only when length ≥ 7 and returns the total |

**Part (b) – `countHighScoring` (3 points)**

| Pt | Earned when the response… |
|---|---|
| 1 | separates the sentence into words using `indexOf` / `substring` (any correct method) |
| 1 | calls `scoreWord` on each word, **including the last word** |
| 1 | counts words with score `>= min` and returns the count |

Common mistakes: missing the last word (no space after it), using `>` instead of `>=`, re-writing the scoring logic instead of calling `scoreWord`.
