# 2.10 – String Algorithms

**Unit 2 – Selection and Iteration** · Topics 2.10
**Concepts:** traversing a String with a loop, `substring`, building a new String

📖 **Study first:** [2.10 Implementing String Algorithms](../../../lessons/unit-2.md#210-implementing-string-algorithms)

## Your task

Write static methods in `StringAlgos.java`:

- `countVowels(String s)` – counts a, e, i, o, u (either case)
- `reverse(String s)` – `"java" → "avaj"`
- `isPalindrome(String s)` – ignores case. `"Level" → true`
- `removeSpaces(String s)` – `"a b  c" → "abc"`
- `countOccurrences(String s, String word)` – how many times `word` appears (may overlap). `("banana", "ana") → 2`

## Check your work

```bash
javac *.java
java StringAlgosTest
```

Every line prints `PASS` when your code is correct. If a line says `FAIL`, it shows what was expected and what your code returned.

Stuck? Re-read the lesson, trace your code by hand with the failing input, and only then look at the reference solution in [`solutions/`](../../../solutions/unit-2-selection-and-iteration/2.10-string-algorithms).
