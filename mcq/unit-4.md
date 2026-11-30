# Unit 4 – Multiple-Choice Practice

12 questions in the style of the AP exam (4 answer choices each). Allow about **2 minutes per question** (the real exam: 42 questions in 90 minutes).

**How to use:** answer every question on paper first, tracing code by hand. Then open the answers. For every question you miss, re-read the lesson topic listed next to it.

Lesson: [Unit 4](../lessons/unit-4.md)

---

### Question 1

What are the contents of `a` after this code runs?

```java
int[] a = {2, 4, 6, 8};
for (int i = 1; i < a.length; i++) {
    a[i] = a[i] + a[i - 1];
}
```

- **(A)** {2, 6, 12, 20}
- **(B)** {2, 6, 10, 14}
- **(C)** {6, 10, 14, 8}
- **(D)** {2, 4, 6, 8}

<details><summary>Show answer</summary>

**Answer: (A)**. Each element becomes itself plus the **already updated** previous element: 4+2=6, 6+6=12, 8+12=20.

Topic: [4.5](../lessons/unit-4.md#45-implementing-array-algorithms)

</details>

---

### Question 2

What are the contents of `a` after this code runs?

```java
int[] a = {1, 2, 3};
for (int v : a) {
    v = v * 10;
}
```

- **(A)** {1, 2, 3}
- **(B)** {10, 20, 30}
- **(C)** {0, 0, 0}
- **(D)** Nothing; a compile error occurs

<details><summary>Show answer</summary>

**Answer: (A)**. In an enhanced for loop, `v` is a copy of each element. Changing `v` does not change the array.

Topic: [4.4](../lessons/unit-4.md#44-array-traversals)

</details>

---

### Question 3

What is printed?

```java
ArrayList<Integer> list = new ArrayList<Integer>();
list.add(5);
list.add(7);
list.add(0, 3);
list.set(2, 9);
list.remove(1);
list.add(4);
System.out.println(list);
```

- **(A)** [3, 9, 4]
- **(B)** [3, 5, 9, 4]
- **(C)** [5, 9, 4]
- **(D)** [3, 7, 4]

<details><summary>Show answer</summary>

**Answer: (A)**. [5] → [5, 7] → add(0, 3): [3, 5, 7] → set(2, 9): [3, 5, 9] → remove(1): [3, 9] → [3, 9, 4].

Topic: [4.8](../lessons/unit-4.md#48-arraylist-methods)

</details>

---

### Question 4

`list` contains `[4, 6, 6, 3, 8]`. The code is meant to remove all even numbers. What does `list` contain afterwards?

```java
for (int i = 0; i < list.size(); i++) {
    if (list.get(i) % 2 == 0) {
        list.remove(i);
    }
}
```

- **(A)** [3]
- **(B)** [6, 3]
- **(C)** [6, 3, 8]
- **(D)** An `IndexOutOfBoundsException` is thrown

<details><summary>Show answer</summary>

**Answer: (B)**. After removing index 0, the first 6 slides into index 0 and `i++` skips it. Then index 1 (the second 6) is removed, then index 2 (8). The first 6 is never checked. Traverse backward to fix this.

Topic: [4.9](../lessons/unit-4.md#49-arraylist-traversals)

</details>

---

### Question 5

What is printed?

```java
int[][] g = {{1, 2, 3}, {4, 5, 6}};
int sum = 0;
for (int c = 0; c < g[0].length; c++) {
    sum += g[g.length - 1][c] * c;
}
System.out.println(sum);
```

- **(A)** 17
- **(B)** 15
- **(C)** 8
- **(D)** 32

<details><summary>Show answer</summary>

**Answer: (A)**. `g[g.length - 1]` is the last row {4, 5, 6}. Sum = 4·0 + 5·1 + 6·2 = 17.

Topic: [4.12](../lessons/unit-4.md#412-2d-array-traversals)

</details>

---

### Question 6

What is printed?

```java
int[][] g = {{1, 2, 3}, {4, 5, 6}};
for (int c = 0; c < g[0].length; c++) {
    for (int r = 0; r < g.length; r++) {
        System.out.print(g[r][c] + " ");
    }
}
```

- **(A)** 1 4 2 5 3 6 
- **(B)** 1 2 3 4 5 6 
- **(C)** 6 5 4 3 2 1 
- **(D)** 1 3 5 2 4 6 

<details><summary>Show answer</summary>

**Answer: (A)**. The outer loop is over columns, so this is column-major order: column 0 (1, 4), column 1 (2, 5), column 2 (3, 6).

Topic: [4.12](../lessons/unit-4.md#412-2d-array-traversals)

</details>

---

### Question 7

Binary search (the version in Topic 4.14) is used to find 30 in the sorted array `{3, 8, 12, 17, 21, 25, 30, 41}`. Which elements are compared with 30, in order?

- **(A)** 17, 25, 30
- **(B)** 21, 30
- **(C)** 17, 30
- **(D)** 12, 25, 30

<details><summary>Show answer</summary>

**Answer: (A)**. low 0, high 7 → mid 3 (17), go right. low 4, high 7 → mid 5 (25), go right. low 6, high 7 → mid 6 (30), found.

Topic: [4.14](../lessons/unit-4.md#414-searching-algorithms)

</details>

---

### Question 8

The array `{6, 3, 8, 1, 5}` is being sorted with **selection sort** into ascending order. What does it look like after two passes?

- **(A)** {1, 3, 8, 6, 5}
- **(B)** {3, 6, 8, 1, 5}
- **(C)** {1, 3, 5, 6, 8}
- **(D)** {1, 3, 6, 8, 5}

<details><summary>Show answer</summary>

**Answer: (A)**. Pass 1 swaps the minimum (1) into index 0: {1, 3, 8, 6, 5}. Pass 2: 3 is already the minimum of the rest, so nothing moves. Option B is insertion sort after two passes.

Topic: [4.15](../lessons/unit-4.md#415-sorting-algorithms)

</details>

---

### Question 9

What is returned by `mystery(4052)`?

```java
public static int mystery(int n) {
    if (n < 10) {
        return n;
    }
    return mystery(n / 10) + n % 10;
}
```

- **(A)** 11
- **(B)** 4052
- **(C)** 2504
- **(D)** 9

<details><summary>Show answer</summary>

**Answer: (A)**. `mystery` adds the digits: mystery(4052) = mystery(405) + 2 = mystery(40) + 5 + 2 = mystery(4) + 0 + 5 + 2 = 4 + 0 + 5 + 2 = 11.

Topic: [4.16](../lessons/unit-4.md#416-recursion)

</details>

---

### Question 10

What is returned by `go("ab")`?

```java
public static String go(String s) {
    if (s.length() == 0) {
        return "";
    }
    return s.substring(0, 1) + go(s.substring(1)) + s.substring(0, 1);
}
```

- **(A)** abba
- **(B)** abab
- **(C)** ab
- **(D)** baab

<details><summary>Show answer</summary>

**Answer: (A)**. go("ab") = "a" + go("b") + "a"; go("b") = "b" + go("") + "b" = "bb". So the result is "abba".

Topic: [4.16](../lessons/unit-4.md#416-recursion)

</details>

---

### Question 11

What is printed?

```java
int[][] m = new int[3][5];
System.out.println(m.length + m[0].length);
```

- **(A)** 8
- **(B)** 15
- **(C)** 3
- **(D)** 5

<details><summary>Show answer</summary>

**Answer: (A)**. `m.length` is the number of rows (3); `m[0].length` is the number of columns (5).

Topic: [4.11](../lessons/unit-4.md#411-2d-array-creation-and-access)

</details>

---

### Question 12

Which statement about merge sort is true?

- **(A)** It splits the data into halves, sorts each half recursively, and merges the sorted halves
- **(B)** It repeatedly finds the smallest remaining element and swaps it into place
- **(C)** It only works if the data is already partially sorted
- **(D)** It cannot be used on an array of Strings

<details><summary>Show answer</summary>

**Answer: (A)**. B describes selection sort. Merge sort works on any comparable data.

Topic: [4.17](../lessons/unit-4.md#417-recursive-searching-and-sorting)

</details>

---
