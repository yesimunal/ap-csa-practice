# FRQ 3 practice – Playlist

**Question type:** Data Analysis with ArrayList · **Suggested time:** 22 minutes

## How to practice

1. Set a timer for 22 minutes (the real exam gives 90 minutes for 4 FRQs).
2. Write your answer in `Playlist.java` **without compiling or running it**. On the real exam you type your code in the Bluebook app and cannot run it.
3. When time is up, grade yourself with the scoring guideline in [`solutions/frq/3a-playlist/SCORING.md`](../../solutions/frq/3a-playlist/SCORING.md).
4. Only then compile and run the tests: `javac *.java` then `java PlaylistTest`.

---

The `Song` class is given (see `Song.java`). Do not change it.

```java
public class Song {
    public Song(String title, String artist, int seconds)
    public String getTitle()
    public String getArtist()
    public int getSeconds()
}
```

A `Playlist` stores its songs in an `ArrayList<Song>`. Write the `Playlist` method `removeArtist`. It removes **every** song by the given artist from `songs` and returns the **total number of seconds** of the removed songs. The order of the remaining songs must not change. Use `equals` to compare artist names.

Example: `songs` contains

| Index | Title | Artist | Seconds |
|---|---|---|---|
| 0 | "Yellow" | "Coldplay" | 266 |
| 1 | "Fix You" | "Coldplay" | 295 |
| 2 | "Halo" | "Beyonce" | 261 |
| 3 | "Clocks" | "Coldplay" | 307 |

`removeArtist("Coldplay")` returns `868`, and `songs` now contains only "Halo".
`removeArtist("Adele")` returns `0` and does not change `songs`.

```java
public int removeArtist(String artist)
```
