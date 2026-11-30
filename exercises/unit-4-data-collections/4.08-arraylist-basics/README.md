# 4.08 – Score Stats with ArrayList

**Unit 4 – Data Collections** · Topics 4.7–4.9

**Concepts:** wrapper classes (`Integer`, `Double`), autoboxing, `ArrayList` methods and traversals

📖 **Study first:** [4.7 Wrapper Classes](../../../lessons/unit-4.md#47-wrapper-classes), [4.8 ArrayList Methods](../../../lessons/unit-4.md#48-arraylist-methods), [4.9 ArrayList Traversals](../../../lessons/unit-4.md#49-arraylist-traversals)

## Your task

Write static methods in `ScoreStats.java`:

- `toList(int[] scores)` – returns an `ArrayList<Integer>` with the same values (autoboxing)
- `average(ArrayList<Integer> scores)` – as a `double` (list is not empty)
- `passing(ArrayList<Integer> scores, int cutoff)` – a **new** list of scores `>= cutoff`, same order
- `replaceAll(ArrayList<Integer> scores, int oldVal, int newVal)` – changes the list in place using `set`

## Check your work

```bash
javac *.java
java ScoreStatsTest
```

Every line prints `PASS` when your code is correct. If a line says `FAIL`, it shows what was expected and what your code returned.

**Watch your code run step by step:** in Codespaces, open `ScoreStatsTest.java`, click in the margin next to a line in your method to set a breakpoint (red dot), then click **Debug** above `main`. Use **Step Over** / **Step Into** and watch the variables change. See [Step through your code](../../../README.md#step-through-your-code).

Stuck? Re-read the lesson, trace your code by hand with the failing input, and only then look at the reference solution in [`solutions/`](../../../solutions/unit-4-data-collections/4.08-arraylist-basics).
