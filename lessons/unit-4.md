# Unit 4 – Data Collections

**Exam weight:** 30–40% of the multiple-choice section, the largest unit. Two of the four FRQs come from here: **FRQ 3 (Data Analysis with ArrayList)** and **FRQ 4 (2D Array)**.
**After this unit you can:** store many values in arrays, ArrayLists and 2D arrays; read data files; search, sort and use recursion.

---

## 4.1 Ethical and Social Issues Around Data Collection

Programs that collect data about people raise questions you may see on the exam:

- **Privacy:** personal data can be leaked, sold or combined to identify someone.
- **Security:** stored data must be protected from unauthorized access.
- **Bias:** if the collected data is not representative, the program's results can be unfair to some groups.
- **Consent:** people should know what is collected and why.

---

## 4.2 Introduction to Using Data Sets

A **data set** is a collection of related values (e.g. daily temperatures, test scores). Programs use data sets to find patterns, answer questions and make predictions. Before analyzing, ask: Is the data complete? Is it accurate? Is it representative? Does it contain errors or missing values?

---

## 4.3 Array Creation and Access

An **array** stores a **fixed number** of values of the **same type**.

```java
int[] scores = new int[5];             // {0, 0, 0, 0, 0}
String[] names = new String[3];        // {null, null, null}
double[] temps = {21.5, 19.0, 23.2};   // initializer list
```

- Indexes go from `0` to `arr.length - 1`.
- `length` is a field, **no parentheses**: `arr.length` (but `s.length()` for Strings and `list.size()` for ArrayLists).
- Default values: `0` for `int`, `0.0` for `double`, `false` for `boolean`, `null` for objects.
- Accessing index `-1` or `arr.length` throws `ArrayIndexOutOfBoundsException`.

---

## 4.4 Array Traversals

```java
// Indexed for loop: use when you need the index or want to CHANGE elements
for (int i = 0; i < arr.length; i++) {
    arr[i] = arr[i] * 2;
}

// Enhanced for loop: read-only access to each value
for (int value : arr) {
    sum += value;
}
```

**Exam traps:** in an enhanced for loop, assigning to the loop variable (`value = 0;`) does **not** change the array. Traversing backward: `for (int i = arr.length - 1; i >= 0; i--)`.



▶ **Step through:** [why an enhanced for loop can't change an array](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Demo%20%7B%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20int%5B%5D%20arr%20%3D%20%7B1%2C%202%2C%203%7D%3B%0A%20%20%20%20%20%20%20%20for%20%28int%20v%20%3A%20arr%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20v%20%3D%20v%20*%2010%3B%0A%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%20%20%20%20for%20%28int%20i%20%3D%200%3B%20i%20%3C%20arr.length%3B%20i%2B%2B%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20arr%5Bi%5D%20%3D%20arr%5Bi%5D%20*%2010%3B%0A%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%20%20%20%20System.out.println%28arr%5B0%5D%20%2B%20%22%20%22%20%2B%20arr%5B1%5D%20%2B%20%22%20%22%20%2B%20arr%5B2%5D%29%3B%0A%20%20%20%20%7D%0A%7D&mode=display&py=java) — watch every variable change, one line at a time.

**Exercise:** [4.03 Array Basics](../exercises/unit-4-data-collections/4.03-array-basics) covers 4.1–4.4.

---

## 4.5 Implementing Array Algorithms

Standard algorithms you must be able to write from memory:

```java
// Average
int sum = 0;
for (int v : arr) { sum += v; }
double avg = (double) sum / arr.length;

// Maximum (start with arr[0], not 0)
int max = arr[0];
for (int v : arr) { if (v > max) { max = v; } }

// Compare adjacent elements: stop at length - 1
for (int i = 0; i < arr.length - 1; i++) {
    if (arr[i] > arr[i + 1]) { /* not sorted */ }
}

// Check for duplicates: nested loop, j starts at i + 1
for (int i = 0; i < arr.length; i++)
    for (int j = i + 1; j < arr.length; j++)
        if (arr[i] == arr[j]) { return true; }

// Shift left by one (rotate)
int first = arr[0];
for (int i = 0; i < arr.length - 1; i++) { arr[i] = arr[i + 1]; }
arr[arr.length - 1] = first;

// Reverse in place: swap from both ends
for (int i = 0; i < arr.length / 2; i++) {
    int temp = arr[i];
    arr[i] = arr[arr.length - 1 - i];
    arr[arr.length - 1 - i] = temp;
}
```



▶ **Step through:** [reversing an array in place](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Demo%20%7B%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20int%5B%5D%20arr%20%3D%20%7B1%2C%202%2C%203%2C%204%2C%205%7D%3B%0A%20%20%20%20%20%20%20%20for%20%28int%20i%20%3D%200%3B%20i%20%3C%20arr.length%20%2F%202%3B%20i%2B%2B%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20int%20temp%20%3D%20arr%5Bi%5D%3B%0A%20%20%20%20%20%20%20%20%20%20%20%20arr%5Bi%5D%20%3D%20arr%5Barr.length%20-%201%20-%20i%5D%3B%0A%20%20%20%20%20%20%20%20%20%20%20%20arr%5Barr.length%20-%201%20-%20i%5D%20%3D%20temp%3B%0A%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%20%20%20%20System.out.println%28arr%5B0%5D%20%2B%20%22%20%22%20%2B%20arr%5B4%5D%29%3B%0A%20%20%20%20%7D%0A%7D&mode=display&py=java) — watch every variable change, one line at a time.

**Exercise:** [4.05 Array Algorithms](../exercises/unit-4-data-collections/4.05-array-algorithms)

---

## 4.6 Using Text Files

```java
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public static int sumFile(String fileName) throws IOException {
    Scanner in = new Scanner(new File(fileName));
    int sum = 0;
    while (in.hasNextInt()) {
        sum += in.nextInt();
    }
    in.close();
    return sum;
}
```

| Method | Use |
|---|---|
| `hasNext()` / `hasNextInt()` / `hasNextDouble()` / `hasNextLine()` | is there more to read? |
| `next()` | next word (token) |
| `nextInt()` / `nextDouble()` | next number |
| `nextLine()` | rest of the current line |
| `close()` | close the file when done |

A method that opens a file must declare `throws IOException`, because the file might not exist.

A common pattern: read a file into an `ArrayList`, then analyze it.

**Exercise:** [4.06 Reading Text Files](../exercises/unit-4-data-collections/4.06-text-files)

---

## 4.7 Wrapper Classes

`ArrayList` can only hold objects, so primitives are stored in **wrapper classes**: `Integer` for `int`, `Double` for `double`.

- **Autoboxing:** `int` → `Integer` automatically (`list.add(5)`).
- **Unboxing:** `Integer` → `int` automatically (`int x = list.get(0)`).
- `Integer.MAX_VALUE`, `Integer.MIN_VALUE`
- `Integer.parseInt("42")` → `42`, `Double.parseDouble("3.5")` → `3.5`

**Exam traps:** comparing two `Integer` objects with `==` compares references. Use `.equals`, or unbox one side to `int`.

---

## 4.8 ArrayList Methods

An `ArrayList` is a **resizable** list. `import java.util.ArrayList;`

```java
ArrayList<String> list = new ArrayList<String>();
```

| Method | Does |
|---|---|
| `size()` | number of elements |
| `add(obj)` | appends to the end, returns `true` |
| `add(index, obj)` | inserts at `index`, shifts later elements right |
| `get(index)` | returns the element |
| `set(index, obj)` | replaces, **returns the old element** |
| `remove(index)` | removes, shifts later elements left, **returns the removed element** |

```java
list.add("a"); list.add("b"); list.add("c");  // [a, b, c]
list.add(1, "x");                              // [a, x, b, c]
list.set(0, "z");                              // [z, x, b, c]
list.remove(2);                                // [z, x, c]
```

---

## 4.9 ArrayList Traversals

```java
for (int i = 0; i < list.size(); i++) { ... list.get(i) ... }
for (String s : list) { ... }
```

**Removing while traversing is the #1 ArrayList trap.** When you remove index `i`, the next element slides into `i`, and `i++` skips it. Two correct ways:

```java
// 1. Traverse backward
for (int i = list.size() - 1; i >= 0; i--) {
    if (list.get(i).length() < 3) { list.remove(i); }
}

// 2. Only advance when you don't remove
int i = 0;
while (i < list.size()) {
    if (list.get(i).length() < 3) { list.remove(i); }
    else { i++; }
}
```

**Never add or remove inside an enhanced for loop**: it throws `ConcurrentModificationException`.



▶ **Step through:** [the remove-while-traversing bug, then the backward fix](https://pythontutor.com/visualize.html?via=ai#code=import%20java.util.ArrayList%3B%0A%0Apublic%20class%20Demo%20%7B%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20ArrayList%3CInteger%3E%20list%20%3D%20new%20ArrayList%3CInteger%3E%28%29%3B%0A%20%20%20%20%20%20%20%20list.add%284%29%3B%20list.add%286%29%3B%20list.add%286%29%3B%20list.add%283%29%3B%20list.add%288%29%3B%0A%20%20%20%20%20%20%20%20for%20%28int%20i%20%3D%200%3B%20i%20%3C%20list.size%28%29%3B%20i%2B%2B%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20if%20%28list.get%28i%29%20%25%202%20%3D%3D%200%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20%20%20%20%20list.remove%28i%29%3B%0A%20%20%20%20%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%20%20%20%20System.out.println%28list%29%3B%0A%0A%20%20%20%20%20%20%20%20ArrayList%3CInteger%3E%20list2%20%3D%20new%20ArrayList%3CInteger%3E%28%29%3B%0A%20%20%20%20%20%20%20%20list2.add%284%29%3B%20list2.add%286%29%3B%20list2.add%286%29%3B%20list2.add%283%29%3B%20list2.add%288%29%3B%0A%20%20%20%20%20%20%20%20for%20%28int%20i%20%3D%20list2.size%28%29%20-%201%3B%20i%20%3E%3D%200%3B%20i--%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20if%20%28list2.get%28i%29%20%25%202%20%3D%3D%200%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20%20%20%20%20list2.remove%28i%29%3B%0A%20%20%20%20%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%20%20%20%20System.out.println%28list2%29%3B%0A%20%20%20%20%7D%0A%7D&mode=display&py=java) — watch every variable change, one line at a time.

**Exercise:** [4.08 Score Stats with ArrayList](../exercises/unit-4-data-collections/4.08-arraylist-basics) covers 4.7–4.9.

---

## 4.10 Implementing ArrayList Algorithms

The same algorithms as arrays, plus: filter into a new list, insert in sorted position, remove duplicates, combine data from several lists.

```java
// Insert into a sorted list
int i = 0;
while (i < list.size() && list.get(i) < value) { i++; }
list.add(i, value);
```

**FRQ 3 (Data Analysis with ArrayList)** gives you a class that stores an `ArrayList` of objects and asks you to write one method that analyzes or changes it. Typical tasks: count, average, find best, filter, remove items that meet a condition.

**Exercise:** [4.10 ArrayList Algorithms](../exercises/unit-4-data-collections/4.10-arraylist-algorithms)

---

## 4.11 2D Array Creation and Access

A 2D array is an **array of arrays**: rows and columns.

```java
int[][] grid = new int[3][4];      // 3 rows, 4 columns, all 0
int[][] g = { {1, 2, 3},
              {4, 5, 6} };         // 2 rows, 3 columns

g[1][2]          // 6   (row 1, column 2)
g.length         // 2   number of rows
g[0].length      // 3   number of columns
```

---

## 4.12 2D Array Traversals

**Row-major order** (row by row) is the standard:

```java
for (int r = 0; r < g.length; r++) {
    for (int c = 0; c < g[0].length; c++) {
        System.out.print(g[r][c] + " ");
    }
}
// 1 2 3 4 5 6
```

**Column-major order** (column by column): swap the loops.

```java
for (int c = 0; c < g[0].length; c++) {
    for (int r = 0; r < g.length; r++) {
        System.out.print(g[r][c] + " ");
    }
}
// 1 4 2 5 3 6
```

Enhanced for loops (row-major, read-only):

```java
for (int[] row : g) {
    for (int value : row) { ... }
}
```



▶ **Step through:** [row-major and column-major traversal](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Demo%20%7B%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20int%5B%5D%5B%5D%20g%20%3D%20%7B%7B1%2C%202%2C%203%7D%2C%20%7B4%2C%205%2C%206%7D%7D%3B%0A%20%20%20%20%20%20%20%20for%20%28int%20r%20%3D%200%3B%20r%20%3C%20g.length%3B%20r%2B%2B%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20for%20%28int%20c%20%3D%200%3B%20c%20%3C%20g%5B0%5D.length%3B%20c%2B%2B%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20%20%20%20%20System.out.print%28g%5Br%5D%5Bc%5D%20%2B%20%22%20%22%29%3B%0A%20%20%20%20%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%20%20%20%20System.out.println%28%29%3B%0A%20%20%20%20%20%20%20%20for%20%28int%20c%20%3D%200%3B%20c%20%3C%20g%5B0%5D.length%3B%20c%2B%2B%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20for%20%28int%20r%20%3D%200%3B%20r%20%3C%20g.length%3B%20r%2B%2B%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20%20%20%20%20System.out.print%28g%5Br%5D%5Bc%5D%20%2B%20%22%20%22%29%3B%0A%20%20%20%20%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%20%20%20%20System.out.println%28%29%3B%0A%20%20%20%20%7D%0A%7D&mode=display&py=java) — watch every variable change, one line at a time.

---

## 4.13 Implementing 2D Array Algorithms

```java
// Sum of one row
int sum = 0;
for (int c = 0; c < g[r].length; c++) { sum += g[r][c]; }

// Sum of one column
for (int row = 0; row < g.length; row++) { sum += g[row][c]; }

// Check neighbors safely (stay inside the bounds)
if (r > 0) { /* up: g[r - 1][c] */ }
if (r < g.length - 1) { /* down: g[r + 1][c] */ }
```

**FRQ 4 (2D Array)** usually stores a 2D array of numbers or objects in a class and asks you to traverse it to compute something or to create/modify a 2D array.

**Exam traps:** using `g.length` for the number of columns. Mixing up `[r][c]` order.

**Exercise:** [4.11 2D Arrays](../exercises/unit-4-data-collections/4.11-2d-arrays) covers 4.11–4.13.

---

## 4.14 Searching Algorithms

**Linear (sequential) search:** check each element in order. Works on any array or list. Worst case: `n` checks.

**Binary search:** only works on **sorted** data. Look at the middle; discard the half that can't contain the target. Worst case: about `log₂(n)` checks (1,000,000 elements → about 20 checks).

```java
int low = 0, high = arr.length - 1;
while (low <= high) {
    int mid = (low + high) / 2;
    if (arr[mid] == target) { return mid; }
    else if (arr[mid] < target) { low = mid + 1; }
    else { high = mid - 1; }
}
return -1;
```

**Exam traps:** be able to list which elements binary search looks at (`mid` values) for a given target.



▶ **Step through:** [binary search](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Demo%20%7B%0A%20%20%20%20public%20static%20int%20binarySearch%28int%5B%5D%20arr%2C%20int%20target%29%20%7B%0A%20%20%20%20%20%20%20%20int%20low%20%3D%200%3B%0A%20%20%20%20%20%20%20%20int%20high%20%3D%20arr.length%20-%201%3B%0A%20%20%20%20%20%20%20%20while%20%28low%20%3C%3D%20high%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20int%20mid%20%3D%20%28low%20%2B%20high%29%20%2F%202%3B%0A%20%20%20%20%20%20%20%20%20%20%20%20if%20%28arr%5Bmid%5D%20%3D%3D%20target%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20%20%20%20%20return%20mid%3B%0A%20%20%20%20%20%20%20%20%20%20%20%20%7D%20else%20if%20%28arr%5Bmid%5D%20%3C%20target%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20%20%20%20%20low%20%3D%20mid%20%2B%201%3B%0A%20%20%20%20%20%20%20%20%20%20%20%20%7D%20else%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20%20%20%20%20high%20%3D%20mid%20-%201%3B%0A%20%20%20%20%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%20%20%20%20return%20-1%3B%0A%20%20%20%20%7D%0A%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20int%5B%5D%20arr%20%3D%20%7B3%2C%208%2C%2012%2C%2017%2C%2021%2C%2025%2C%2030%2C%2041%7D%3B%0A%20%20%20%20%20%20%20%20System.out.println%28binarySearch%28arr%2C%2030%29%29%3B%0A%20%20%20%20%20%20%20%20System.out.println%28binarySearch%28arr%2C%205%29%29%3B%0A%20%20%20%20%7D%0A%7D&mode=display&py=java) — watch every variable change, one line at a time.

**Exercise:** [4.14 Linear and Binary Search](../exercises/unit-4-data-collections/4.14-searching)

---

## 4.15 Sorting Algorithms

**Selection sort:** for each position `i`, find the smallest element in the rest of the array and swap it into position `i`. After pass `k`, the first `k` elements are sorted and final.

**Insertion sort:** take each element and insert it into its correct place among the elements before it (shifting larger ones right). After pass `k`, the first `k + 1` elements are sorted relative to each other but may still move.

```java
// Insertion sort
for (int i = 1; i < arr.length; i++) {
    int key = arr[i];
    int j = i - 1;
    while (j >= 0 && arr[j] > key) {
        arr[j + 1] = arr[j];
        j--;
    }
    arr[j + 1] = key;
}
```

Trace example: `{5, 2, 4, 1}`

| After pass | Selection sort | Insertion sort |
|---|---|---|
| 1 | `{1, 2, 4, 5}` | `{2, 5, 4, 1}` |
| 2 | `{1, 2, 4, 5}` | `{2, 4, 5, 1}` |
| 3 | `{1, 2, 4, 5}` | `{1, 2, 4, 5}` |

Insertion sort is fast on data that is already almost sorted.



▶ **Step through:** [selection sort and insertion sort](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Demo%20%7B%0A%20%20%20%20public%20static%20void%20selectionSort%28int%5B%5D%20arr%29%20%7B%0A%20%20%20%20%20%20%20%20for%20%28int%20i%20%3D%200%3B%20i%20%3C%20arr.length%20-%201%3B%20i%2B%2B%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20int%20minIndex%20%3D%20i%3B%0A%20%20%20%20%20%20%20%20%20%20%20%20for%20%28int%20j%20%3D%20i%20%2B%201%3B%20j%20%3C%20arr.length%3B%20j%2B%2B%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20%20%20%20%20if%20%28arr%5Bj%5D%20%3C%20arr%5BminIndex%5D%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20%20%20%20%20%20%20%20%20minIndex%20%3D%20j%3B%0A%20%20%20%20%20%20%20%20%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%20%20%20%20%20%20%20%20int%20temp%20%3D%20arr%5Bi%5D%3B%0A%20%20%20%20%20%20%20%20%20%20%20%20arr%5Bi%5D%20%3D%20arr%5BminIndex%5D%3B%0A%20%20%20%20%20%20%20%20%20%20%20%20arr%5BminIndex%5D%20%3D%20temp%3B%0A%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%7D%0A%0A%20%20%20%20public%20static%20void%20insertionSort%28int%5B%5D%20arr%29%20%7B%0A%20%20%20%20%20%20%20%20for%20%28int%20i%20%3D%201%3B%20i%20%3C%20arr.length%3B%20i%2B%2B%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20int%20key%20%3D%20arr%5Bi%5D%3B%0A%20%20%20%20%20%20%20%20%20%20%20%20int%20j%20%3D%20i%20-%201%3B%0A%20%20%20%20%20%20%20%20%20%20%20%20while%20%28j%20%3E%3D%200%20%26%26%20arr%5Bj%5D%20%3E%20key%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20%20%20%20%20arr%5Bj%20%2B%201%5D%20%3D%20arr%5Bj%5D%3B%0A%20%20%20%20%20%20%20%20%20%20%20%20%20%20%20%20j--%3B%0A%20%20%20%20%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%20%20%20%20%20%20%20%20arr%5Bj%20%2B%201%5D%20%3D%20key%3B%0A%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%7D%0A%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20int%5B%5D%20a%20%3D%20%7B5%2C%202%2C%204%2C%201%7D%3B%0A%20%20%20%20%20%20%20%20selectionSort%28a%29%3B%0A%20%20%20%20%20%20%20%20int%5B%5D%20b%20%3D%20%7B5%2C%202%2C%204%2C%201%7D%3B%0A%20%20%20%20%20%20%20%20insertionSort%28b%29%3B%0A%20%20%20%20%20%20%20%20System.out.println%28a%5B0%5D%20%2B%20%22%20%22%20%2B%20a%5B3%5D%20%2B%20%22%20%22%20%2B%20b%5B0%5D%20%2B%20%22%20%22%20%2B%20b%5B3%5D%29%3B%0A%20%20%20%20%7D%0A%7D&mode=display&py=java) — watch every variable change, one line at a time.

**Exercise:** [4.15 Selection and Insertion Sort](../exercises/unit-4-data-collections/4.15-sorting)

---

## 4.16 Recursion

A **recursive method** calls itself. Every recursive method needs:

1. A **base case** that stops the recursion.
2. A **recursive call** that moves toward the base case.

```java
public static int factorial(int n) {
    if (n <= 1) {            // base case
        return 1;
    }
    return n * factorial(n - 1);   // recursive call
}
```

**Tracing:** write each call on its own line, then return values back up.

```
factorial(4) = 4 * factorial(3)
             = 4 * 3 * factorial(2)
             = 4 * 3 * 2 * factorial(1)
             = 4 * 3 * 2 * 1 = 24
```

Without a base case (or if the call doesn't get closer to it), you get infinite recursion → `StackOverflowError`.

On the exam you mainly **trace** recursive code; writing recursion is less common.



▶ **Step through:** [a recursive factorial call stack](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Demo%20%7B%0A%20%20%20%20public%20static%20int%20factorial%28int%20n%29%20%7B%0A%20%20%20%20%20%20%20%20if%20%28n%20%3C%3D%201%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20return%201%3B%0A%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%20%20%20%20return%20n%20*%20factorial%28n%20-%201%29%3B%0A%20%20%20%20%7D%0A%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20System.out.println%28factorial%284%29%29%3B%0A%20%20%20%20%7D%0A%7D&mode=display&py=java) — watch every variable change, one line at a time.

**Exercise:** [4.16 Recursion](../exercises/unit-4-data-collections/4.16-recursion)

---

## 4.17 Recursive Searching and Sorting

**Recursive binary search:** same idea as the loop version, but each call searches half the range.

**Merge sort:** divide and conquer.

1. Split the array into two halves.
2. Recursively sort each half.
3. **Merge** the two sorted halves into one sorted array.

Merge sort is much faster than selection or insertion sort on large data, but needs extra memory for the temporary array.

Trace for `{38, 27, 43, 3}`:

```
split:  {38, 27} {43, 3}
split:  {38} {27} {43} {3}
merge:  {27, 38} {3, 43}
merge:  {3, 27, 38, 43}
```



▶ **Step through:** [merge sort](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Demo%20%7B%0A%20%20%20%20public%20static%20void%20mergeSort%28int%5B%5D%20arr%2C%20int%20low%2C%20int%20high%29%20%7B%0A%20%20%20%20%20%20%20%20if%20%28low%20%3E%3D%20high%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20return%3B%0A%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%20%20%20%20int%20mid%20%3D%20%28low%20%2B%20high%29%20%2F%202%3B%0A%20%20%20%20%20%20%20%20mergeSort%28arr%2C%20low%2C%20mid%29%3B%0A%20%20%20%20%20%20%20%20mergeSort%28arr%2C%20mid%20%2B%201%2C%20high%29%3B%0A%20%20%20%20%20%20%20%20merge%28arr%2C%20low%2C%20mid%2C%20high%29%3B%0A%20%20%20%20%7D%0A%0A%20%20%20%20public%20static%20void%20merge%28int%5B%5D%20arr%2C%20int%20low%2C%20int%20mid%2C%20int%20high%29%20%7B%0A%20%20%20%20%20%20%20%20int%5B%5D%20temp%20%3D%20new%20int%5Bhigh%20-%20low%20%2B%201%5D%3B%0A%20%20%20%20%20%20%20%20int%20i%20%3D%20low%2C%20j%20%3D%20mid%20%2B%201%2C%20k%20%3D%200%3B%0A%20%20%20%20%20%20%20%20while%20%28i%20%3C%3D%20mid%20%26%26%20j%20%3C%3D%20high%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20if%20%28arr%5Bi%5D%20%3C%3D%20arr%5Bj%5D%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20%20%20%20%20temp%5Bk%2B%2B%5D%20%3D%20arr%5Bi%2B%2B%5D%3B%0A%20%20%20%20%20%20%20%20%20%20%20%20%7D%20else%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20%20%20%20%20temp%5Bk%2B%2B%5D%20%3D%20arr%5Bj%2B%2B%5D%3B%0A%20%20%20%20%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%20%20%20%20while%20%28i%20%3C%3D%20mid%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20temp%5Bk%2B%2B%5D%20%3D%20arr%5Bi%2B%2B%5D%3B%0A%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%20%20%20%20while%20%28j%20%3C%3D%20high%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20temp%5Bk%2B%2B%5D%20%3D%20arr%5Bj%2B%2B%5D%3B%0A%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%20%20%20%20for%20%28k%20%3D%200%3B%20k%20%3C%20temp.length%3B%20k%2B%2B%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20arr%5Blow%20%2B%20k%5D%20%3D%20temp%5Bk%5D%3B%0A%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%7D%0A%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20int%5B%5D%20arr%20%3D%20%7B38%2C%2027%2C%2043%2C%203%7D%3B%0A%20%20%20%20%20%20%20%20mergeSort%28arr%2C%200%2C%20arr.length%20-%201%29%3B%0A%20%20%20%20%20%20%20%20System.out.println%28arr%5B0%5D%20%2B%20%22%20%22%20%2B%20arr%5B1%5D%20%2B%20%22%20%22%20%2B%20arr%5B2%5D%20%2B%20%22%20%22%20%2B%20arr%5B3%5D%29%3B%0A%20%20%20%20%7D%0A%7D&mode=display&py=java) — watch every variable change, one line at a time.

**Exercise:** [4.17 Recursive Binary Search and Merge Sort](../exercises/unit-4-data-collections/4.17-recursive-search-sort)

---

## Unit 4 checklist

- [ ] I know `arr.length`, `s.length()` and `list.size()` and never mix them up.
- [ ] I can remove from an ArrayList while traversing without skipping elements.
- [ ] I can traverse a 2D array in row-major and column-major order.
- [ ] I can trace binary search, selection sort, insertion sort and merge sort by hand.
- [ ] I can trace any recursive method and identify its base case.
- [ ] I finished all 10 Unit 4 exercises, the [Unit 4 MCQ set](../mcq/unit-4.md), and the [FRQ 3 and FRQ 4 practice](../frq).
