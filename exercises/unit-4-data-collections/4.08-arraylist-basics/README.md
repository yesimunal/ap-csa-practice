# 4.08 – Score Stats with ArrayList

**Unit 4 – Data Collections** · CED topics 4.7–4.9
**Concepts:** wrapper classes (`Integer`, `Double`), autoboxing, `ArrayList` methods and traversals

Write static methods in `ScoreStats.java`:

- `toList(int[] scores)` – returns an `ArrayList<Integer>` with the same values (autoboxing)
- `average(ArrayList<Integer> scores)` – as a `double` (list is not empty)
- `passing(ArrayList<Integer> scores, int cutoff)` – a **new** list of scores `>= cutoff`, same order
- `replaceAll(ArrayList<Integer> scores, int oldVal, int newVal)` – changes the list in place using `set`

> 🇹🇷 ArrayList ve sarmalayıcı sınıflarla (Integer) not listesi işle.

## Run the tests

```bash
javac *.java
java ScoreStatsTest
```

Every line says `PASS` when your code is correct.
