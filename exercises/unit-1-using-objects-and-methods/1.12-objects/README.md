# 1.12 – Using Objects

**Unit 1 – Using Objects and Methods** · Topics 1.12–1.14

**Concepts:** creating objects with `new`, calling instance methods, `null`

📖 **Study first:** [1.12 Objects: Instances of Classes](../../../lessons/unit-1.md#112-objects-instances-of-classes), [1.13 Object Creation and Storage (Instantiation)](../../../lessons/unit-1.md#113-object-creation-and-storage-instantiation), [1.14 Calling Instance Methods](../../../lessons/unit-1.md#114-calling-instance-methods)

## Your task

`Rectangle.java` is **already written** — read it, don't change it.
In `Shapes.java` write static methods that *use* Rectangle objects:

- `makeSquare(int side)` – creates and returns a new `Rectangle`
- `totalArea(Rectangle a, Rectangle b)` – sum of the areas (call `getArea()`)
- `isSquare(Rectangle r)` – `true` if width equals height
- `safeArea(Rectangle r)` – returns `0` if `r` is `null`, otherwise its area

## Check your work

```bash
javac *.java
java ShapesTest
```

Every line prints `PASS` when your code is correct. If a line says `FAIL`, it shows what was expected and what your code returned.

**Watch your code run step by step:** in Codespaces, open `ShapesTest.java`, click in the margin next to a line in your method to set a breakpoint (red dot), then click **Debug** above `main`. Use **Step Over** / **Step Into** and watch the variables change. See [Step through your code](../../../README.md#step-through-your-code).

Stuck? Re-read the lesson, trace your code by hand with the failing input, and only then look at the reference solution in [`solutions/`](../../../solutions/unit-1-using-objects-and-methods/1.12-objects).
