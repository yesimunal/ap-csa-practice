# 4.17 – Recursive Binary Search and Merge Sort

**Unit 4 – Data Collections** · CED topics 4.17
**Concepts:** recursive binary search, merge sort, divide and conquer

Write in `DivideConquer.java`:

- `binarySearch(int[] sorted, int target, int low, int high)` – **recursive**; index or `-1`
- `merge(int[] arr, int low, int mid, int high)` – merges the sorted halves `arr[low..mid]` and `arr[mid+1..high]`
- `mergeSort(int[] arr, int low, int high)` – recursive; sorts `arr[low..high]` using `merge`

`mergeSort(int[] arr)` is given and calls your method.

> 🇹🇷 Böl ve yönet: özyinelemeli ikili arama ve birleştirmeli sıralama (merge sort).

## Run the tests

```bash
javac *.java
java DivideConquerTest
```

Every line says `PASS` when your code is correct.
