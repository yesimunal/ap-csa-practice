# 4.11 – 2D Arrays: Seating Chart

**Unit 4 – Data Collections** · Topics 4.11–4.13

**Concepts:** creating 2D arrays, row-major and column-major traversal, 2D algorithms

📖 **Study first:** [4.11 2D Array Creation and Access](../../../lessons/unit-4.md#411-2d-array-creation-and-access), [4.12 2D Array Traversals](../../../lessons/unit-4.md#412-2d-array-traversals), [4.13 Implementing 2D Array Algorithms](../../../lessons/unit-4.md#413-implementing-2d-array-algorithms)

## Your task

Write static methods in `Grid.java` (all grids are rectangular):

- `rowSum(int[][] g, int row)`
- `colSum(int[][] g, int col)`
- `count(int[][] g, int target)` – how many cells equal `target` (use nested enhanced for loops)
- `diagonalSum(int[][] g)` – sum of `g[0][0], g[1][1], ...` (square grid)
- `transpose(int[][] g)` – returns a **new** grid where rows become columns

## Check your work

```bash
javac *.java
java GridTest
```

Every line prints `PASS` when your code is correct. If a line says `FAIL`, it shows what was expected and what your code returned.

**Watch your code run step by step:** in Codespaces, open `GridTest.java`, click in the margin next to a line in your method to set a breakpoint (red dot), then click **Debug** above `main`. Use **Step Over** / **Step Into** and watch the variables change. See [Step through your code](../../../README.md#step-through-your-code).

Stuck? Re-read the lesson, trace your code by hand with the failing input, and only then look at the reference solution in [`solutions/`](../../../solutions/unit-4-data-collections/4.11-2d-arrays).
