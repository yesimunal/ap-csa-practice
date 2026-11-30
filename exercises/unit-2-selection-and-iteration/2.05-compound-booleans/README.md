# 2.05 – Compound Booleans

**Unit 2 – Selection and Iteration** · Topics 2.5–2.6

**Concepts:** `&&`, `||`, `!`, short-circuit evaluation, De Morgan's laws

📖 **Study first:** [2.5 Compound Boolean Expressions](../../../lessons/unit-2.md#25-compound-boolean-expressions), [2.6 Comparing Boolean Expressions](../../../lessons/unit-2.md#26-comparing-boolean-expressions)

## Your task

Write **one-line** static methods in `Rules.java` (each body is a single `return` statement):

- `canRide(int heightCm, boolean withAdult)` – taller than 140, **or** at least 120 with an adult
- `inRange(int x, int low, int high)` – `low <= x <= high`
- `outOfRange(int x, int low, int high)` – write it using `!` and `inRange`, then rewrite it with De Morgan's law in a comment
- `safeDivides(int a, int b)` – `true` if `b != 0` and `a` is divisible by `b`. Use short-circuiting so it never divides by zero.

## Check your work

```bash
javac *.java
java RulesTest
```

Every line prints `PASS` when your code is correct. If a line says `FAIL`, it shows what was expected and what your code returned.

**Watch your code run step by step:** in Codespaces, open `RulesTest.java`, click in the margin next to a line in your method to set a breakpoint (red dot), then click **Debug** above `main`. Use **Step Over** / **Step Into** and watch the variables change. See [Step through your code](../../../README.md#step-through-your-code).

Stuck? Re-read the lesson, trace your code by hand with the failing input, and only then look at the reference solution in [`solutions/`](../../../solutions/unit-2-selection-and-iteration/2.05-compound-booleans).
