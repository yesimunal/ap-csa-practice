# 2.07 – Digit Sum

**Unit 2 – Selection and Iteration** · Topics 2.7

**Concepts:** `while` loops, `% 10` and `/ 10`

📖 **Study first:** [2.7 while Loops](../../../lessons/unit-2.md#27-while-loops)

## Your task

In `DigitSum.java` write, using `while` loops and **no Strings**:

- `digitSum(int n)` – sum of the digits (`n >= 0`). `472 → 13`
- `countEvenDigits(int n)` – how many digits are even. `472 → 2`. Note: `0` has one digit, which is even.
- `reverseDigits(int n)` – `1230 → 321`

## Check your work

```bash
javac *.java
java DigitSumTest
```

Every line prints `PASS` when your code is correct. If a line says `FAIL`, it shows what was expected and what your code returned.

**Watch your code run step by step:** in Codespaces, open `DigitSumTest.java`, click in the margin next to a line in your method to set a breakpoint (red dot), then click **Debug** above `main`. Use **Step Over** / **Step Into** and watch the variables change. See [Step through your code](../../../README.md#step-through-your-code).

Stuck? Re-read the lesson, trace your code by hand with the failing input, and only then look at the reference solution in [`solutions/`](../../../solutions/unit-2-selection-and-iteration/2.07-while-loops).
