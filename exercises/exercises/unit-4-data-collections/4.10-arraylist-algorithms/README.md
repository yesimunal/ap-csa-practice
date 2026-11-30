# 4.10 – ArrayList Algorithms

**Unit 4 – Data Collections** · Topics 4.10
**Concepts:** removing while traversing, inserting at an index, building lists

📖 **Study first:** [4.10 Implementing ArrayList Algorithms](../../../lessons/unit-4.md#410-implementing-arraylist-algorithms)

## Your task

Write static methods in `ListAlgos.java`:

- `removeShort(ArrayList<String> words, int minLength)` – removes words shorter than `minLength` **from the list** (careful with indexes when removing — try traversing backward!)
- `insertSorted(ArrayList<Integer> sorted, int value)` – inserts `value` into an already sorted list so it stays sorted
- `removeDuplicates(ArrayList<String> list)` – returns a **new** list with only the first occurrence of each word

## Check your work

```bash
javac *.java
java ListAlgosTest
```

Every line prints `PASS` when your code is correct. If a line says `FAIL`, it shows what was expected and what your code returned.

Stuck? Re-read the lesson, trace your code by hand with the failing input, and only then look at the reference solution in [`solutions/`](../../../solutions/unit-4-data-collections/4.10-arraylist-algorithms).
