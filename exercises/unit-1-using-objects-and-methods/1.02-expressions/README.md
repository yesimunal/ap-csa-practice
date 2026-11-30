# 1.02 – Time Calculator

**Unit 1 – Using Objects and Methods** · CED topics 1.1–1.3
**Concepts:** variables, int/double, `/` and `%`, String concatenation

Write static methods in `TimeCalc.java`:

- `hours(int totalSeconds)` – whole hours. `3725 → 1`
- `minutes(int totalSeconds)` – remaining whole minutes after hours. `3725 → 2`
- `seconds(int totalSeconds)` – remaining seconds. `3725 → 5`
- `format(int totalSeconds)` – returns `"h:m:s"`, e.g. `"1:2:5"`
- `average(int a, int b, int c)` – the average as a `double` (watch out for integer division!)

> 🇹🇷 Saniyeyi saat/dakika/saniyeye çevir; tam sayı bölmesine dikkat ederek ortalama hesapla.

## Run the tests

```bash
javac *.java
java TimeCalcTest
```

Every line says `PASS` when your code is correct.
