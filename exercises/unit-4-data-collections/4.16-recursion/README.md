# 4.16 – Recursion

**Unit 4 – Data Collections** · Topics 4.16

**Concepts:** base case, recursive call, tracing the call stack

📖 **Study first:** [4.16 Recursion](../../../lessons/unit-4.md#416-recursion)

## Your task

Write **recursive** static methods in `Recursion.java` — no loops allowed!

- `power(int base, int exp)` – `exp >= 0`
- `sumDigits(int n)` – `n >= 0`
- `reverse(String s)`
- `countX(String s)` – how many `"x"` characters
- `sumArray(int[] arr, int start)` – sum of `arr[start]` to the end

For each method, identify the **base case** first.

## Check your work

```bash
javac *.java
java RecursionTest
```

Every line prints `PASS` when your code is correct. If a line says `FAIL`, it shows what was expected and what your code returned.

**Watch your code run step by step:** in Codespaces, open `RecursionTest.java`, click in the margin next to a line in your method to set a breakpoint (red dot), then click **Debug** above `main`. Use **Step Over** / **Step Into** and watch the variables change. See [Step through your code](../../../README.md#step-through-your-code).

Stuck? Re-read the lesson, trace your code by hand with the failing input, and only then look at the reference solution in [`solutions/`](../../../solutions/unit-4-data-collections/4.16-recursion).
