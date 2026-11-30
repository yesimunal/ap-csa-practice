# 2.05 – Compound Booleans

**Unit 2 – Selection and Iteration** · CED topics 2.5–2.6
**Concepts:** `&&`, `||`, `!`, short-circuit evaluation, De Morgan's laws

Write **one-line** static methods in `Rules.java` (each body is a single `return` statement):

- `canRide(int heightCm, boolean withAdult)` – taller than 140, **or** at least 120 with an adult
- `inRange(int x, int low, int high)` – `low <= x <= high`
- `outOfRange(int x, int low, int high)` – write it using `!` and `inRange`, then rewrite it with De Morgan's law in a comment
- `safeDivides(int a, int b)` – `true` if `b != 0` and `a` is divisible by `b`. Use short-circuiting so it never divides by zero.

> 🇹🇷 &&, || ve ! ile bileşik koşullar yaz; De Morgan kuralını uygula.

## Run the tests

```bash
javac *.java
java RulesTest
```

Every line says `PASS` when your code is correct.
