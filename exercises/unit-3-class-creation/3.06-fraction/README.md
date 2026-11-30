# 3.06 – Fraction

**Unit 3 – Class Creation** · CED topics 3.6
**Concepts:** passing and returning object references, creating new objects in methods, `toString`

Complete the `Fraction` class. Fractions are always stored **in lowest terms** with a positive denominator.

- constructor `Fraction(int num, int den)` – simplify using the given `gcd` helper; if `den` is negative, flip both signs
- `getNumerator()`, `getDenominator()`
- `multiply(Fraction other)` – returns a **new** Fraction; does not change `this` or `other`
- `add(Fraction other)` – returns a new Fraction
- `toString()` – `"3/4"`; if the denominator is 1, just `"3"`

> 🇹🇷 Nesne referanslarını parametre olarak al ve yeni nesne döndür.

## Run the tests

```bash
javac *.java
java FractionTest
```

Every line says `PASS` when your code is correct.
