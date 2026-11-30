# 4.16 – Recursion

**Unit 4 – Data Collections** · CED topics 4.16
**Concepts:** base case, recursive call, tracing the call stack

Write **recursive** static methods in `Recursion.java` — no loops allowed!

- `power(int base, int exp)` – `exp >= 0`
- `sumDigits(int n)` – `n >= 0`
- `reverse(String s)`
- `countX(String s)` – how many `"x"` characters
- `sumArray(int[] arr, int start)` – sum of `arr[start]` to the end

For each method, identify the **base case** first.

> 🇹🇷 Döngü kullanmadan özyinelemeli (recursive) metotlar yaz; önce temel durumu belirle.

## Run the tests

```bash
javac *.java
java RecursionTest
```

Every line says `PASS` when your code is correct.
