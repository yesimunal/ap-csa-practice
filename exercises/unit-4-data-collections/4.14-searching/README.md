# 4.14 – Linear and Binary Search

**Unit 4 – Data Collections** · CED topics 4.14
**Concepts:** linear search, binary search, counting comparisons

Write static methods in `Search.java` (iterative, no recursion yet):

- `linearSearch(int[] arr, int target)` – index of the first match or `-1`
- `linearSearch(ArrayList<String> list, String target)` – overloaded version for a list
- `binarySearch(int[] sorted, int target)` – index or `-1`
- `binarySteps(int[] sorted, int target)` – how many times the binary search loop body runs

**Think:** for a sorted array of 1,000,000 elements, about how many steps does each search need in the worst case?

> 🇹🇷 Doğrusal ve ikili arama algoritmalarını yaz ve adım sayılarını karşılaştır.

## Run the tests

```bash
javac *.java
java SearchTest
```

Every line says `PASS` when your code is correct.
