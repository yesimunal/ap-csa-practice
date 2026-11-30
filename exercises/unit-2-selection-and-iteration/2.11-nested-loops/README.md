# 2.11 – Nested Loops

**Unit 2 – Selection and Iteration** · CED topics 2.11–2.12
**Concepts:** nested iteration, building patterns, counting loop executions (run-time analysis)

Write static methods in `Nested.java`:

- `triangle(int n)` – returns rows of stars, each row ending with `"\n"`. `triangle(3)` → `"*\n**\n***\n"`
- `countEqualPairs(String s)` – number of pairs `i < j` where the characters at `i` and `j` are equal. `"abca" → 1`, `"aaa" → 3`
- `innerLoopRuns(int n)` – return how many times the body of this loop runs, **without** running it — find the formula:

```java
for (int i = 0; i < n; i++)
    for (int j = i; j < n; j++)
        // body
```

**Think:** if `s` gets twice as long, how much longer does `countEqualPairs` take?

> 🇹🇷 İç içe döngülerle desen oluştur; iç döngünün kaç kez çalıştığını analiz et.

## Run the tests

```bash
javac *.java
java NestedTest
```

Every line says `PASS` when your code is correct.
