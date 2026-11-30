# 2.08 – For Loops

**Unit 2 – Selection and Iteration** · Topics 2.8–2.9

**Concepts:** `for` loops, accumulators, counting, early return

📖 **Study first:** [2.8 for Loops](../../../lessons/unit-2.md#28-for-loops), [2.9 Implementing Selection and Iteration Algorithms](../../../lessons/unit-2.md#29-implementing-selection-and-iteration-algorithms)

## Your task

Write static methods in `Loops.java` using `for` loops:

- `sumOfMultiples(int limit, int k)` – sum of positive multiples of `k` that are `<= limit`. `(10, 3) → 18`
- `factorial(int n)` – `n!` as a `long`. `0! = 1`
- `isPrime(int n)` – `true` for primes; `n < 2` is not prime
- `countPrimes(int limit)` – how many primes are `<= limit` (reuse `isPrime`)

## Check your work

```bash
javac *.java
java LoopsTest
```

Every line prints `PASS` when your code is correct. If a line says `FAIL`, it shows what was expected and what your code returned.

**Watch your code run step by step:** in Codespaces, open `LoopsTest.java`, click in the margin next to a line in your method to set a breakpoint (red dot), then click **Debug** above `main`. Use **Step Over** / **Step Into** and watch the variables change. See [Step through your code](../../../README.md#step-through-your-code).

Stuck? Re-read the lesson, trace your code by hand with the failing input, and only then look at the reference solution in [`solutions/`](../../../solutions/unit-2-selection-and-iteration/2.08-for-loops).
