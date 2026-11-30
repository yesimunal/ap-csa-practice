# 3.07 – Student IDs

**Unit 3 – Class Creation** · Topics 3.7–3.8

**Concepts:** `static` variables and methods, scope, `public` vs `private`

📖 **Study first:** [3.7 Class Variables and Methods](../../../lessons/unit-3.md#37-class-variables-and-methods), [3.8 Scope and Access](../../../lessons/unit-3.md#38-scope-and-access)

## Your task

Complete the `Student` class:

- a `private static int` that counts how many Student objects have been created
- each student gets a unique id: the first student is `1001`, the next `1002`, ...
- `getName()`, `getId()`
- `static int getCount()` – how many students exist
- `static void resetCount()` – sets the count back to 0 (so ids start at 1001 again)

**Scope question:** which variables are local, which are instance, which are class (static) variables?

## Check your work

```bash
javac *.java
java StudentTest
```

Every line prints `PASS` when your code is correct. If a line says `FAIL`, it shows what was expected and what your code returned.

**Watch your code run step by step:** in Codespaces, open `StudentTest.java`, click in the margin next to a line in your method to set a breakpoint (red dot), then click **Debug** above `main`. Use **Step Over** / **Step Into** and watch the variables change. See [Step through your code](../../../README.md#step-through-your-code).

Stuck? Re-read the lesson, trace your code by hand with the failing input, and only then look at the reference solution in [`solutions/`](../../../solutions/unit-3-class-creation/3.07-static-members).
