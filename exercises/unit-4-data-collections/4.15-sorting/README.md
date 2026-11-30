# 4.15 – Selection and Insertion Sort

**Unit 4 – Data Collections** · CED topics 4.15
**Concepts:** selection sort, insertion sort, swapping, tracing passes

Write static methods in `Sorts.java` that sort **in place** (ascending):

- `selectionSort(int[] arr)`
- `insertionSort(int[] arr)`
- `insertionSort(ArrayList<String> list)` – alphabetical, using `compareTo`
- `selectionPass(int[] arr, int pass)` – performs only the first `pass` passes of selection sort (useful for tracing questions!)

> 🇹🇷 Seçmeli ve eklemeli sıralama algoritmalarını yaz; geçişleri izle.

## Run the tests

```bash
javac *.java
java SortsTest
```

Every line says `PASS` when your code is correct.
