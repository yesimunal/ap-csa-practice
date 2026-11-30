# 2.10 – String Algorithms

**Unit 2 – Selection and Iteration** · CED topics 2.10
**Concepts:** traversing a String with a loop, `substring`, building a new String

Write static methods in `StringAlgos.java`:

- `countVowels(String s)` – counts a, e, i, o, u (either case)
- `reverse(String s)` – `"java" → "avaj"`
- `isPalindrome(String s)` – ignores case. `"Level" → true`
- `removeSpaces(String s)` – `"a b  c" → "abc"`
- `countOccurrences(String s, String word)` – how many times `word` appears (may overlap). `("banana", "ana") → 2`

> 🇹🇷 Bir String'i döngüyle karakter karakter dolaşan algoritmalar yaz.

## Run the tests

```bash
javac *.java
java StringAlgosTest
```

Every line says `PASS` when your code is correct.
