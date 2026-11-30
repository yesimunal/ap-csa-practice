# 1.09 – Temperature

**Unit 1 – Using Objects and Methods** · Topics 1.7–1.10

**Concepts:** method signatures, parameters, return values, calling class methods

📖 **Study first:** [1.7 Application Program Interface (API) and Libraries](../../../lessons/unit-1.md#17-application-program-interface-api-and-libraries), [1.8 Documentation with Comments](../../../lessons/unit-1.md#18-documentation-with-comments), [1.9 Method Signatures](../../../lessons/unit-1.md#19-method-signatures), [1.10 Calling Class Methods](../../../lessons/unit-1.md#110-calling-class-methods)

## Your task

Write two static methods in `Temperature.java`:

- `celsiusToFahrenheit(double c)` returns `c * 9 / 5 + 32`
- `roundedFahrenheit(double c)` returns the Fahrenheit value rounded to the nearest int. **Call** `celsiusToFahrenheit` instead of repeating the formula.

Add a `/** Javadoc */` comment above each method (topic 1.8).

## Check your work

```bash
javac *.java
java TemperatureTest
```

Every line prints `PASS` when your code is correct. If a line says `FAIL`, it shows what was expected and what your code returned.

**Watch your code run step by step:** in Codespaces, open `TemperatureTest.java`, click in the margin next to a line in your method to set a breakpoint (red dot), then click **Debug** above `main`. Use **Step Over** / **Step Into** and watch the variables change. See [Step through your code](../../../README.md#step-through-your-code).

Stuck? Re-read the lesson, trace your code by hand with the failing input, and only then look at the reference solution in [`solutions/`](../../../solutions/unit-1-using-objects-and-methods/1.09-temperature).
