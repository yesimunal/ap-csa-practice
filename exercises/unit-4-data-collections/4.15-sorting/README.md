# 4.15 – Selection and Insertion Sort

**Unit 4 – Data Collections** · Topics 4.15

**Concepts:** selection sort, insertion sort, swapping, tracing passes

📖 **Study first:** [4.15 Sorting Algorithms](../../../lessons/unit-4.md#415-sorting-algorithms)

## Your task

Write static methods in `Sorts.java` that sort **in place** (ascending):

- `selectionSort(int[] arr)`
- `insertionSort(int[] arr)`
- `insertionSort(ArrayList<String> list)` – alphabetical, using `compareTo`
- `selectionPass(int[] arr, int pass)` – performs only the first `pass` passes of selection sort (useful for tracing questions!)

## Check your work

```bash
javac *.java
java SortsTest
```

Every line prints `PASS` when your code is correct. If a line says `FAIL`, it shows what was expected and what your code returned.

**Watch your code run step by step:** in Codespaces, open `SortsTest.java`, click in the margin next to a line in your method to set a breakpoint (red dot), then click **Debug** above `main`. Use **Step Over** / **Step Into** and watch the variables change. See [Step through your code](../../../README.md#step-through-your-code).

Stuck? Re-read the lesson, trace your code by hand with the failing input, and only then look at the reference solution in [`solutions/`](../../../solutions/unit-4-data-collections/4.15-sorting).
