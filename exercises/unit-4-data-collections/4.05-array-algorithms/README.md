# 4.05 – Array Algorithms

**Unit 4 – Data Collections** · CED topics 4.5
**Concepts:** standard algorithms: duplicates, sorted check, shift/rotate, pairs of elements

Write static methods in `ArrayAlgos.java`:

- `isSorted(int[] arr)` – `true` if in non-decreasing order
- `hasDuplicates(int[] arr)` – `true` if any value appears twice
- `rotateLeft(int[] arr)` – modifies `arr` **in place**: `{1, 2, 3, 4} → {2, 3, 4, 1}`
- `longestRun(int[] arr)` – length of the longest streak of equal adjacent values. `{1, 2, 2, 2, 3, 3} → 3` (`arr.length > 0`)

> 🇹🇷 Dizilerle standart algoritmalar: sıralı mı, tekrar var mı, kaydırma, en uzun seri.

## Run the tests

```bash
javac *.java
java ArrayAlgosTest
```

Every line says `PASS` when your code is correct.
