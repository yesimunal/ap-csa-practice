# 1.11 – Math Class

**Unit 1 – Using Objects and Methods** · Topics 1.11

**Concepts:** `Math.sqrt`, `Math.pow`, `Math.abs`, `Math.random`

📖 **Study first:** [1.11 Math Class](../../../lessons/unit-1.md#111-math-class)

## Your task

Write static methods in `MathPractice.java`:

- `hypotenuse(double a, double b)` – uses `Math.sqrt` and `Math.pow`
- `distance(int x1, int y1, int x2, int y2)` – distance between two points
- `randomInRange(int min, int max)` – a random int from `min` to `max` **inclusive**, using `Math.random()`
- `absDifference(int a, int b)` – uses `Math.abs`

## Check your work

```bash
javac *.java
java MathPracticeTest
```

Every line prints `PASS` when your code is correct. If a line says `FAIL`, it shows what was expected and what your code returned.

**Watch your code run step by step:** in Codespaces, open `MathPracticeTest.java`, click in the margin next to a line in your method to set a breakpoint (red dot), then click **Debug** above `main`. Use **Step Over** / **Step Into** and watch the variables change. See [Step through your code](../../../README.md#step-through-your-code).

Stuck? Re-read the lesson, trace your code by hand with the failing input, and only then look at the reference solution in [`solutions/`](../../../solutions/unit-1-using-objects-and-methods/1.11-math-class).
