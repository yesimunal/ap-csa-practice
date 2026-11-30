# 4.03 – Array Basics

**Unit 4 – Data Collections** · Topics 4.1–4.4

**Concepts:** creating arrays, indexing, `length`, standard and enhanced `for` traversals

📖 **Study first:** [4.1 Ethical and Social Issues Around Data Collection](../../../lessons/unit-4.md#41-ethical-and-social-issues-around-data-collection), [4.2 Introduction to Using Data Sets](../../../lessons/unit-4.md#42-introduction-to-using-data-sets), [4.3 Array Creation and Access](../../../lessons/unit-4.md#43-array-creation-and-access), [4.4 Array Traversals](../../../lessons/unit-4.md#44-array-traversals)

## Your task

Write static methods in `ArrayBasics.java`:

- `sum(int[] arr)` – use an **enhanced** for loop
- `countAbove(int[] arr, int limit)` – how many elements are `> limit`
- `reversed(int[] arr)` – returns a **new** array in reverse order (the original is unchanged)
- `indexOfMax(int[] arr)` – index of the first largest element (`arr.length > 0`)
- `squares(int n)` – a new array `{1, 4, 9, ..., n*n}`

**Discuss (4.1–4.2):** this data could be students' scores. Who should be allowed to see it? What could go wrong if it leaked?

## Check your work

```bash
javac *.java
java ArrayBasicsTest
```

Every line prints `PASS` when your code is correct. If a line says `FAIL`, it shows what was expected and what your code returned.

**Watch your code run step by step:** in Codespaces, open `ArrayBasicsTest.java`, click in the margin next to a line in your method to set a breakpoint (red dot), then click **Debug** above `main`. Use **Step Over** / **Step Into** and watch the variables change. See [Step through your code](../../../README.md#step-through-your-code).

Stuck? Re-read the lesson, trace your code by hand with the failing input, and only then look at the reference solution in [`solutions/`](../../../solutions/unit-4-data-collections/4.03-array-basics).
