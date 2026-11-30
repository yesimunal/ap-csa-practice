# 1.15 – String Methods

**Unit 1 – Using Objects and Methods** · Topics 1.15
**Concepts:** `length`, `substring`, `indexOf`, `equals`, `compareTo`, `toUpperCase`

📖 **Study first:** [1.15 String Manipulation](../../../lessons/unit-1.md#115-string-manipulation)

## Your task

Write static methods in `StringPractice.java` **without loops**:

- `initials(String first, String last)` – `("Ada", "Lovelace") → "AL"` (uppercase)
- `middleChar(String s)` – the middle character as a String; for even length, the left of the two middles. `"java" → "a"`
- `swapHalves(String s)` – `"abcdef" → "defabc"` (for odd length, the first half is the shorter one)
- `containsIgnoreCase(String s, String target)` – use `indexOf` and `toLowerCase`
- `comesFirst(String a, String b)` – the one that comes first alphabetically, using `compareTo`

## Check your work

```bash
javac *.java
java StringPracticeTest
```

Every line prints `PASS` when your code is correct. If a line says `FAIL`, it shows what was expected and what your code returned.

Stuck? Re-read the lesson, trace your code by hand with the failing input, and only then look at the reference solution in [`solutions/`](../../../solutions/unit-1-using-objects-and-methods/1.15-strings).
