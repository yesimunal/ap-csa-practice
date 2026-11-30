# 4.03 – Array Basics

**Unit 4 – Data Collections** · CED topics 4.1–4.4
**Concepts:** creating arrays, indexing, `length`, standard and enhanced `for` traversals

Write static methods in `ArrayBasics.java`:

- `sum(int[] arr)` – use an **enhanced** for loop
- `countAbove(int[] arr, int limit)` – how many elements are `> limit`
- `reversed(int[] arr)` – returns a **new** array in reverse order (the original is unchanged)
- `indexOfMax(int[] arr)` – index of the first largest element (`arr.length > 0`)
- `squares(int n)` – a new array `{1, 4, 9, ..., n*n}`

**Discuss (4.1–4.2):** this data could be students' scores. Who should be allowed to see it? What could go wrong if it leaked?

> 🇹🇷 Dizi oluştur, elemanlarına eriş ve dizileri dolaş.

## Run the tests

```bash
javac *.java
java ArrayBasicsTest
```

Every line says `PASS` when your code is correct.
