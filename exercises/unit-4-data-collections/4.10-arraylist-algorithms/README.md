# 4.10 – ArrayList Algorithms

**Unit 4 – Data Collections** · CED topics 4.10
**Concepts:** removing while traversing, inserting at an index, building lists

Write static methods in `ListAlgos.java`:

- `removeShort(ArrayList<String> words, int minLength)` – removes words shorter than `minLength` **from the list** (careful with indexes when removing — try traversing backward!)
- `insertSorted(ArrayList<Integer> sorted, int value)` – inserts `value` into an already sorted list so it stays sorted
- `removeDuplicates(ArrayList<String> list)` – returns a **new** list with only the first occurrence of each word

> 🇹🇷 ArrayList üzerinde silme, sıralı ekleme ve tekrarları kaldırma algoritmaları.

## Run the tests

```bash
javac *.java
java ListAlgosTest
```

Every line says `PASS` when your code is correct.
