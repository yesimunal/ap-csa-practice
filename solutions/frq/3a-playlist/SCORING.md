# Scoring guideline – FRQ 3: Playlist

Grade your answer **before** looking at the reference solution [`Playlist.java`](Playlist.java). Give yourself a point only if your code does exactly what the row describes. Small syntax slips (a missing semicolon) usually do not cost points on the AP exam; wrong logic does.

**Data Analysis with ArrayList (5 points)**

| Pt | Earned when the response… |
|---|---|
| 1 | traverses `songs` (no out-of-bounds access) |
| 1 | accesses each Song's artist with `getArtist()` and compares with `equals` |
| 1 | adds `getSeconds()` of each matching song to a total |
| 1 | removes **all** matching songs, including adjacent ones (no skipped elements) |
| 1 | returns the total and keeps the order of the remaining songs |

Common mistakes: removing in a forward loop with `i++` (skips the next song); removing inside an enhanced for loop; using `==` for Strings.
