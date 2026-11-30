# 1.15 – String Methods

**Unit 1 – Using Objects and Methods** · CED topics 1.15
**Concepts:** `length`, `substring`, `indexOf`, `equals`, `compareTo`, `toUpperCase`

Write static methods in `StringPractice.java` **without loops**:

- `initials(String first, String last)` – `("Ada", "Lovelace") → "AL"` (uppercase)
- `middleChar(String s)` – the middle character as a String; for even length, the left of the two middles. `"java" → "a"`
- `swapHalves(String s)` – `"abcdef" → "defabc"` (for odd length, the first half is the shorter one)
- `containsIgnoreCase(String s, String target)` – use `indexOf` and `toLowerCase`
- `comesFirst(String a, String b)` – the one that comes first alphabetically, using `compareTo`

> 🇹🇷 Döngü kullanmadan String metotlarıyla metin işlemleri yap.

## Run the tests

```bash
javac *.java
java StringPracticeTest
```

Every line says `PASS` when your code is correct.
