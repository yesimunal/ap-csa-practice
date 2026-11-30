# 1.02 – Time Calculator

**Unit 1 – Using Objects and Methods** · Topics 1.1–1.3

**Concepts:** variables, int/double, `/` and `%`, String concatenation

📖 **Study first:** [1.1 Introduction to Algorithms, Programming, and Compilers](../../../lessons/unit-1.md#11-introduction-to-algorithms-programming-and-compilers), [1.2 Variables and Data Types](../../../lessons/unit-1.md#12-variables-and-data-types), [1.3 Expressions and Output](../../../lessons/unit-1.md#13-expressions-and-output)

## Your task

Write static methods in `TimeCalc.java`:

- `hours(int totalSeconds)` – whole hours. `3725 → 1`
- `minutes(int totalSeconds)` – remaining whole minutes after hours. `3725 → 2`
- `seconds(int totalSeconds)` – remaining seconds. `3725 → 5`
- `format(int totalSeconds)` – returns `"h:m:s"`, e.g. `"1:2:5"`
- `average(int a, int b, int c)` – the average as a `double` (watch out for integer division!)

## Check your work

```bash
javac *.java
java TimeCalcTest
```

Every line prints `PASS` when your code is correct. If a line says `FAIL`, it shows what was expected and what your code returned.

**Watch your code run step by step:** in Codespaces, open `TimeCalcTest.java`, click in the margin next to a line in your method to set a breakpoint (red dot), then click **Debug** above `main`. Use **Step Over** / **Step Into** and watch the variables change. See [Step through your code](../../../README.md#step-through-your-code).

Stuck? Re-read the lesson, trace your code by hand with the failing input, and only then look at the reference solution in [`solutions/`](../../../solutions/unit-1-using-objects-and-methods/1.02-expressions).
