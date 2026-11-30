# 4.17 – Recursive Binary Search and Merge Sort

**Unit 4 – Data Collections** · Topics 4.17

**Concepts:** recursive binary search, merge sort, divide and conquer

📖 **Study first:** [4.17 Recursive Searching and Sorting](../../../lessons/unit-4.md#417-recursive-searching-and-sorting)

## Your task

Write in `DivideConquer.java`:

- `binarySearch(int[] sorted, int target, int low, int high)` – **recursive**; index or `-1`
- `merge(int[] arr, int low, int mid, int high)` – merges the sorted halves `arr[low..mid]` and `arr[mid+1..high]`
- `mergeSort(int[] arr, int low, int high)` – recursive; sorts `arr[low..high]` using `merge`

`mergeSort(int[] arr)` is given and calls your method.

## Check your work

```bash
javac *.java
java DivideConquerTest
```

Every line prints `PASS` when your code is correct. If a line says `FAIL`, it shows what was expected and what your code returned.

**Watch your code run step by step:** in Codespaces, open `DivideConquerTest.java`, click in the margin next to a line in your method to set a breakpoint (red dot), then click **Debug** above `main`. Use **Step Over** / **Step Into** and watch the variables change. See [Step through your code](../../../README.md#step-through-your-code).

Stuck? Re-read the lesson, trace your code by hand with the failing input, and only then look at the reference solution in [`solutions/`](../../../solutions/unit-4-data-collections/4.17-recursive-search-sort).
