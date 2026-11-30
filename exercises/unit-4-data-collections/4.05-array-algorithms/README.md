# 4.05 – Array Algorithms

**Unit 4 – Data Collections** · Topics 4.5

**Concepts:** standard algorithms: duplicates, sorted check, shift/rotate, pairs of elements

📖 **Study first:** [4.5 Implementing Array Algorithms](../../../lessons/unit-4.md#45-implementing-array-algorithms)

## Your task

Write static methods in `ArrayAlgos.java`:

- `isSorted(int[] arr)` – `true` if in non-decreasing order
- `hasDuplicates(int[] arr)` – `true` if any value appears twice
- `rotateLeft(int[] arr)` – modifies `arr` **in place**: `{1, 2, 3, 4} → {2, 3, 4, 1}`
- `longestRun(int[] arr)` – length of the longest streak of equal adjacent values. `{1, 2, 2, 2, 3, 3} → 3` (`arr.length > 0`)

## Check your work

```bash
javac *.java
java ArrayAlgosTest
```

Every line prints `PASS` when your code is correct. If a line says `FAIL`, it shows what was expected and what your code returned.

**Watch your code run step by step:** in Codespaces, open `ArrayAlgosTest.java`, click in the margin next to a line in your method to set a breakpoint (red dot), then click **Debug** above `main`. Use **Step Over** / **Step Into** and watch the variables change. See [Step through your code](../../../README.md#step-through-your-code).

Stuck? Re-read the lesson, trace your code by hand with the failing input, and only then look at the reference solution in [`solutions/`](../../../solutions/unit-4-data-collections/4.05-array-algorithms).
