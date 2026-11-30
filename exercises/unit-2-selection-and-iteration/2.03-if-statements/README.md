# 2.03 – Grades and Leap Years

**Unit 2 – Selection and Iteration** · Topics 2.1–2.4

**Concepts:** boolean expressions, `if`/`else if`/`else`, nested ifs

📖 **Study first:** [2.1 Algorithms with Selection and Repetition](../../../lessons/unit-2.md#21-algorithms-with-selection-and-repetition), [2.2 Boolean Expressions](../../../lessons/unit-2.md#22-boolean-expressions), [2.3 if Statements](../../../lessons/unit-2.md#23-if-statements), [2.4 Nested if Statements](../../../lessons/unit-2.md#24-nested-if-statements)

## Your task

Write static methods in `Decisions.java`:

- `letterGrade(int score)` – 90+ `"A"`, 80+ `"B"`, 70+ `"C"`, 60+ `"D"`, otherwise `"F"`
- `isLeapYear(int year)` – divisible by 4, except centuries, unless divisible by 400
- `maxOfThree(int a, int b, int c)` – using only `if` statements (no `Math.max`)

## Check your work

```bash
javac *.java
java DecisionsTest
```

Every line prints `PASS` when your code is correct. If a line says `FAIL`, it shows what was expected and what your code returned.

**Watch your code run step by step:** in Codespaces, open `DecisionsTest.java`, click in the margin next to a line in your method to set a breakpoint (red dot), then click **Debug** above `main`. Use **Step Over** / **Step Into** and watch the variables change. See [Step through your code](../../../README.md#step-through-your-code).

Stuck? Re-read the lesson, trace your code by hand with the failing input, and only then look at the reference solution in [`solutions/`](../../../solutions/unit-2-selection-and-iteration/2.03-if-statements).
