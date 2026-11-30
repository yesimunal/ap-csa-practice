# 4.14 – Linear and Binary Search

**Unit 4 – Data Collections** · Topics 4.14

**Concepts:** linear search, binary search, counting comparisons

📖 **Study first:** [4.14 Searching Algorithms](../../../lessons/unit-4.md#414-searching-algorithms)

## Your task

Write static methods in `Search.java` (iterative, no recursion yet):

- `linearSearch(int[] arr, int target)` – index of the first match or `-1`
- `linearSearch(ArrayList<String> list, String target)` – overloaded version for a list
- `binarySearch(int[] sorted, int target)` – index or `-1`
- `binarySteps(int[] sorted, int target)` – how many times the binary search loop body runs

**Think:** for a sorted array of 1,000,000 elements, about how many steps does each search need in the worst case?

## Check your work

```bash
javac *.java
java SearchTest
```

Every line prints `PASS` when your code is correct. If a line says `FAIL`, it shows what was expected and what your code returned.

**Watch your code run step by step:** in Codespaces, open `SearchTest.java`, click in the margin next to a line in your method to set a breakpoint (red dot), then click **Debug** above `main`. Use **Step Over** / **Step Into** and watch the variables change. See [Step through your code](../../../README.md#step-through-your-code).

Stuck? Re-read the lesson, trace your code by hand with the failing input, and only then look at the reference solution in [`solutions/`](../../../solutions/unit-4-data-collections/4.14-searching).
