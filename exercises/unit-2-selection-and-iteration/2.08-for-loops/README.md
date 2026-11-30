# 2.08 – For Loops

**Unit 2 – Selection and Iteration** · CED topics 2.8–2.9
**Concepts:** `for` loops, accumulators, counting, early return

Write static methods in `Loops.java` using `for` loops:

- `sumOfMultiples(int limit, int k)` – sum of positive multiples of `k` that are `<= limit`. `(10, 3) → 18`
- `factorial(int n)` – `n!` as a `long`. `0! = 1`
- `isPrime(int n)` – `true` for primes; `n < 2` is not prime
- `countPrimes(int limit)` – how many primes are `<= limit` (reuse `isPrime`)

> 🇹🇷 for döngüsüyle toplama, faktöriyel ve asal sayı algoritmaları yaz.

## Run the tests

```bash
javac *.java
java LoopsTest
```

Every line says `PASS` when your code is correct.
