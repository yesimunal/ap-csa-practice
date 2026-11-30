# 3.06 – Fraction

**Unit 3 – Class Creation** · Topics 3.6

**Concepts:** passing and returning object references, creating new objects in methods, `toString`

📖 **Study first:** [3.6 Methods: Passing and Returning References of an Object](../../../lessons/unit-3.md#36-methods-passing-and-returning-references-of-an-object)

## Your task

Complete the `Fraction` class. Fractions are always stored **in lowest terms** with a positive denominator.

- constructor `Fraction(int num, int den)` – simplify using the given `gcd` helper; if `den` is negative, flip both signs
- `getNumerator()`, `getDenominator()`
- `multiply(Fraction other)` – returns a **new** Fraction; does not change `this` or `other`
- `add(Fraction other)` – returns a new Fraction
- `toString()` – `"3/4"`; if the denominator is 1, just `"3"`

## Check your work

```bash
javac *.java
java FractionTest
```

Every line prints `PASS` when your code is correct. If a line says `FAIL`, it shows what was expected and what your code returned.

**Watch your code run step by step:** in Codespaces, open `FractionTest.java`, click in the margin next to a line in your method to set a breakpoint (red dot), then click **Debug** above `main`. Use **Step Over** / **Step Into** and watch the variables change. See [Step through your code](../../../README.md#step-through-your-code).

Stuck? Re-read the lesson, trace your code by hand with the failing input, and only then look at the reference solution in [`solutions/`](../../../solutions/unit-3-class-creation/3.06-fraction).
