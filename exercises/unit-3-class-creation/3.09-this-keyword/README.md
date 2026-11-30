# 3.09 – Point and this

**Unit 3 – Class Creation** · Topics 3.9

**Concepts:** `this` to refer to instance variables and the current object, passing `this`

📖 **Study first:** [3.9 this Keyword](../../../lessons/unit-3.md#39-this-keyword)

## Your task

Complete the `Point` class. Use `this` wherever a parameter has the same name as an instance variable.

- constructor `Point(int x, int y)` – parameters named `x` and `y`
- `getX()`, `getY()`
- `distanceTo(Point other)`
- `translated(int dx, int dy)` – returns a **new** Point, moved
- `isCloserThan(Point a, Point b)` – `true` if `a` is closer to `this` point than `b` is
- `closerOf(Point p)` – returns `this` or `p`, whichever is closer to the origin `(0, 0)` (return `this` on a tie)

## Check your work

```bash
javac *.java
java PointTest
```

Every line prints `PASS` when your code is correct. If a line says `FAIL`, it shows what was expected and what your code returned.

**Watch your code run step by step:** in Codespaces, open `PointTest.java`, click in the margin next to a line in your method to set a breakpoint (red dot), then click **Debug** above `main`. Use **Step Over** / **Step Into** and watch the variables change. See [Step through your code](../../../README.md#step-through-your-code).

Stuck? Re-read the lesson, trace your code by hand with the failing input, and only then look at the reference solution in [`solutions/`](../../../solutions/unit-3-class-creation/3.09-this-keyword).
