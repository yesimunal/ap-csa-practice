# 2.11 – Nested Loops

**Unit 2 – Selection and Iteration** · Topics 2.11–2.12

**Concepts:** nested iteration, building patterns, counting loop executions (run-time analysis)

📖 **Study first:** [2.11 Nested Iteration](../../../lessons/unit-2.md#211-nested-iteration), [2.12 Informal Run-Time Analysis](../../../lessons/unit-2.md#212-informal-run-time-analysis)

## Your task

Write static methods in `Nested.java`:

- `triangle(int n)` – returns rows of stars, each row ending with `"\n"`. `triangle(3)` → `"*\n**\n***\n"`
- `countEqualPairs(String s)` – number of pairs `i < j` where the characters at `i` and `j` are equal. `"abca" → 1`, `"aaa" → 3`
- `innerLoopRuns(int n)` – return how many times the body of this loop runs, **without** running it — find the formula:

```java
for (int i = 0; i < n; i++)
    for (int j = i; j < n; j++)
        // body
```

**Think:** if `s` gets twice as long, how much longer does `countEqualPairs` take?

## Check your work

```bash
javac *.java
java NestedTest
```

Every line prints `PASS` when your code is correct. If a line says `FAIL`, it shows what was expected and what your code returned.

**Watch your code run step by step:** in Codespaces, open `NestedTest.java`, click in the margin next to a line in your method to set a breakpoint (red dot), then click **Debug** above `main`. Use **Step Over** / **Step Into** and watch the variables change. See [Step through your code](../../../README.md#step-through-your-code).

Stuck? Re-read the lesson, trace your code by hand with the failing input, and only then look at the reference solution in [`solutions/`](../../../solutions/unit-2-selection-and-iteration/2.11-nested-loops).
