# 3.09 – Point and this

**Unit 3 – Class Creation** · CED topics 3.9
**Concepts:** `this` to refer to instance variables and the current object, passing `this`

Complete the `Point` class. Use `this` wherever a parameter has the same name as an instance variable.

- constructor `Point(int x, int y)` – parameters named `x` and `y`
- `getX()`, `getY()`
- `distanceTo(Point other)`
- `translated(int dx, int dy)` – returns a **new** Point, moved
- `isCloserThan(Point a, Point b)` – `true` if `a` is closer to `this` point than `b` is
- `closerOf(Point p)` – returns `this` or `p`, whichever is closer to the origin `(0, 0)` (return `this` on a tie)

> 🇹🇷 Parametre ve örnek değişken adı aynı olduğunda this anahtar kelimesini kullan.

## Run the tests

```bash
javac *.java
java PointTest
```

Every line says `PASS` when your code is correct.
