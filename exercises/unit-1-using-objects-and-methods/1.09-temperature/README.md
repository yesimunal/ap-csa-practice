# 1.09 – Temperature

**Unit 1 – Using Objects and Methods** · CED topics 1.7–1.10
**Concepts:** method signatures, parameters, return values, calling class methods

Write two static methods in `Temperature.java`:

- `celsiusToFahrenheit(double c)` returns `c * 9 / 5 + 32`
- `roundedFahrenheit(double c)` returns the Fahrenheit value rounded to the nearest int. **Call** `celsiusToFahrenheit` instead of repeating the formula.

Add a `/** Javadoc */` comment above each method (topic 1.8).

> 🇹🇷 Celsius'u Fahrenheit'a çeviren metotları yaz; bir metodun içinden diğerini çağır.

## Run the tests

```bash
javac *.java
java TemperatureTest
```

Every line says `PASS` when your code is correct.
