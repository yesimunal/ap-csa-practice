# 1.04 – Input and Casting

**Unit 1 – Using Objects and Methods** · Topics 1.4–1.6

**Concepts:** `Scanner` input, casting, compound assignment (`+=`, `++`)

📖 **Study first:** [1.4 Assignment Statements and Input](../../../lessons/unit-1.md#14-assignment-statements-and-input), [1.5 Casting and Range of Variables](../../../lessons/unit-1.md#15-casting-and-range-of-variables), [1.6 Compound Assignment Operators](../../../lessons/unit-1.md#16-compound-assignment-operators)

## Your task

Write static methods in `Casting.java`:

- `readAverage(Scanner in)` – the first number is a count `n`, followed by `n` integers. Return their average as a `double`. Use `+=` to build the sum.
- `roundToInt(double x)` – rounds to the nearest int using casting. Positive: `(int) (x + 0.5)`, negative: `(int) (x - 0.5)`.
- `wrapsAround(int x)` – returns `true` if `x + 1` overflows (hint: compare with `Integer.MAX_VALUE`).

Try it yourself: `Scanner in = new Scanner(System.in);`

## Check your work

```bash
javac *.java
java CastingTest
```

Every line prints `PASS` when your code is correct. If a line says `FAIL`, it shows what was expected and what your code returned.

**Watch your code run step by step:** in Codespaces, open `CastingTest.java`, click in the margin next to a line in your method to set a breakpoint (red dot), then click **Debug** above `main`. Use **Step Over** / **Step Into** and watch the variables change. See [Step through your code](../../../README.md#step-through-your-code).

Stuck? Re-read the lesson, trace your code by hand with the failing input, and only then look at the reference solution in [`solutions/`](../../../solutions/unit-1-using-objects-and-methods/1.04-input-and-casting).
