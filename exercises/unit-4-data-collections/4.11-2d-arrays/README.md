# 4.11 – 2D Arrays: Seating Chart

**Unit 4 – Data Collections** · CED topics 4.11–4.13
**Concepts:** creating 2D arrays, row-major and column-major traversal, 2D algorithms

Write static methods in `Grid.java` (all grids are rectangular):

- `rowSum(int[][] g, int row)`
- `colSum(int[][] g, int col)`
- `count(int[][] g, int target)` – how many cells equal `target` (use nested enhanced for loops)
- `diagonalSum(int[][] g)` – sum of `g[0][0], g[1][1], ...` (square grid)
- `transpose(int[][] g)` – returns a **new** grid where rows become columns

> 🇹🇷 2B dizileri satır ve sütun bazında dolaş.

## Run the tests

```bash
javac *.java
java GridTest
```

Every line says `PASS` when your code is correct.
