# 1.04 – Input and Casting

**Unit 1 – Using Objects and Methods** · CED topics 1.4–1.6
**Concepts:** `Scanner` input, casting, compound assignment (`+=`, `++`)

Write static methods in `Casting.java`:

- `readAverage(Scanner in)` – the first number is a count `n`, followed by `n` integers. Return their average as a `double`. Use `+=` to build the sum.
- `roundToInt(double x)` – rounds to the nearest int using casting. Positive: `(int) (x + 0.5)`, negative: `(int) (x - 0.5)`.
- `wrapsAround(int x)` – returns `true` if `x + 1` overflows (hint: compare with `Integer.MAX_VALUE`).

Try it yourself: `Scanner in = new Scanner(System.in);`

> 🇹🇷 Scanner ile veri oku, tür dönüşümü (casting) ile yuvarla, `int` taşmasını keşfet.

## Run the tests

```bash
javac *.java
java CastingTest
```

Every line says `PASS` when your code is correct.
