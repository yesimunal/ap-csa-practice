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

▶ [Step through this code in the Java visualizer](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Demo%20%7B%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20int%5B%5D%20a%20%3D%20%7B2%2C%204%2C%206%2C%208%7D%3B%0A%20%20%20%20%20%20%20%20for%20%28int%20i%20%3D%201%3B%20i%20%3C%20a.length%3B%20i%2B%2B%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20a%5Bi%5D%20%3D%20a%5Bi%5D%20%2B%20a%5Bi%20-%201%5D%3B%0A%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%20%20%20%20System.out.println%28java.util.Arrays.toString%28a%29.replace%28%22%5B%22%2C%20%22%7B%22%29.replace%28%22%5D%22%2C%20%22%7D%22%29%29%3B%0A%20%20%20%20%7D%0A%7D%0A&mode=display&py=java)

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

▶ [Step through this code in the Java visualizer](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Demo%20%7B%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20int%5B%5D%20a%20%3D%20%7B1%2C%202%2C%203%7D%3B%0A%20%20%20%20%20%20%20%20for%20%28int%20v%20%3A%20a%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20v%20%3D%20v%20*%2010%3B%0A%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%20%20%20%20System.out.println%28java.util.Arrays.toString%28a%29.replace%28%22%5B%22%2C%20%22%7B%22%29.replace%28%22%5D%22%2C%20%22%7D%22%29%29%3B%0A%20%20%20%20%7D%0A%7D%0A&mode=display&py=java)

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

▶ [Step through this code in the Java visualizer](https://pythontutor.com/visualize.html?via=ai#code=import%20java.util.ArrayList%3B%0A%0Apublic%20class%20Demo%20%7B%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20ArrayList%3CInteger%3E%20list%20%3D%20new%20ArrayList%3CInteger%3E%28%29%3B%0A%20%20%20%20%20%20%20%20list.add%285%29%3B%0A%20%20%20%20%20%20%20%20list.add%287%29%3B%0A%20%20%20%20%20%20%20%20list.add%280%2C%203%29%3B%0A%20%20%20%20%20%20%20%20list.set%282%2C%209%29%3B%0A%20%20%20%20%20%20%20%20list.remove%281%29%3B%0A%20%20%20%20%20%20%20%20list.add%284%29%3B%0A%20%20%20%20%20%20%20%20System.out.println%28list%29%3B%0A%20%20%20%20%7D%0A%7D%0A&mode=display&py=java)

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

▶ [Step through this code in the Java visualizer](https://pythontutor.com/visualize.html?via=ai#code=import%20java.util.ArrayList%3B%0A%0Apublic%20class%20Demo%20%7B%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20ArrayList%3CInteger%3E%20list%20%3D%20new%20ArrayList%3CInteger%3E%28java.util.Arrays.asList%284%2C%206%2C%206%2C%203%2C%208%29%29%3B%0A%20%20%20%20%20%20%20%20for%20%28int%20i%20%3D%200%3B%20i%20%3C%20list.size%28%29%3B%20i%2B%2B%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20if%20%28list.get%28i%29%20%25%202%20%3D%3D%200%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20%20%20%20%20list.remove%28i%29%3B%0A%20%20%20%20%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%20%20%20%20System.out.println%28list%29%3B%0A%20%20%20%20%7D%0A%7D%0A&mode=display&py=java)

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

▶ [Step through this code in the Java visualizer](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Demo%20%7B%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20int%5B%5D%5B%5D%20g%20%3D%20%7B%7B1%2C%202%2C%203%7D%2C%20%7B4%2C%205%2C%206%7D%7D%3B%0A%20%20%20%20%20%20%20%20int%20sum%20%3D%200%3B%0A%20%20%20%20%20%20%20%20for%20%28int%20c%20%3D%200%3B%20c%20%3C%20g%5B0%5D.length%3B%20c%2B%2B%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20sum%20%2B%3D%20g%5Bg.length%20-%201%5D%5Bc%5D%20*%20c%3B%0A%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%20%20%20%20System.out.println%28sum%29%3B%0A%20%20%20%20%7D%0A%7D%0A&mode=display&py=java)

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

▶ [Step through this code in the Java visualizer](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Demo%20%7B%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20int%5B%5D%5B%5D%20g%20%3D%20%7B%7B1%2C%202%2C%203%7D%2C%20%7B4%2C%205%2C%206%7D%7D%3B%0A%20%20%20%20%20%20%20%20for%20%28int%20c%20%3D%200%3B%20c%20%3C%20g%5B0%5D.length%3B%20c%2B%2B%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20for%20%28int%20r%20%3D%200%3B%20r%20%3C%20g.length%3B%20r%2B%2B%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20%20%20%20%20System.out.print%28g%5Br%5D%5Bc%5D%20%2B%20%22%20%22%29%3B%0A%20%20%20%20%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%7D%0A%7D%0A&mode=display&py=java)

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

▶ [Step through this code in the Java visualizer](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Demo%20%7B%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20int%5B%5D%20arr%20%3D%20%7B3%2C%208%2C%2012%2C%2017%2C%2021%2C%2025%2C%2030%2C%2041%7D%3B%0A%20%20%20%20%20%20%20%20int%20low%20%3D%200%2C%20high%20%3D%20arr.length%20-%201%3B%20String%20seen%20%3D%20%22%22%3B%0A%20%20%20%20%20%20%20%20while%20%28low%20%3C%3D%20high%29%20%7B%20int%20mid%20%3D%20%28low%20%2B%20high%29%20%2F%202%3B%20seen%20%2B%3D%20%28seen.isEmpty%28%29%20%3F%20%22%22%20%3A%20%22%2C%20%22%29%20%2B%20arr%5Bmid%5D%3B%20if%20%28arr%5Bmid%5D%20%3D%3D%2030%29%20break%3B%20else%20if%20%28arr%5Bmid%5D%20%3C%2030%29%20low%20%3D%20mid%20%2B%201%3B%20else%20high%20%3D%20mid%20-%201%3B%20%7D%0A%20%20%20%20%20%20%20%20System.out.println%28seen%29%3B%0A%20%20%20%20%7D%0A%7D%0A&mode=display&py=java)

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

▶ [Step through this code in the Java visualizer](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Demo%20%7B%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20int%5B%5D%20a%20%3D%20%7B6%2C%203%2C%208%2C%201%2C%205%7D%3B%0A%20%20%20%20%20%20%20%20for%20%28int%20i%20%3D%200%3B%20i%20%3C%202%3B%20i%2B%2B%29%20%7B%20int%20m%20%3D%20i%3B%20for%20%28int%20j%20%3D%20i%20%2B%201%3B%20j%20%3C%20a.length%3B%20j%2B%2B%29%20if%20%28a%5Bj%5D%20%3C%20a%5Bm%5D%29%20m%20%3D%20j%3B%20int%20t%20%3D%20a%5Bi%5D%3B%20a%5Bi%5D%20%3D%20a%5Bm%5D%3B%20a%5Bm%5D%20%3D%20t%3B%20%7D%0A%20%20%20%20%20%20%20%20System.out.println%28java.util.Arrays.toString%28a%29.replace%28%22%5B%22%2C%20%22%7B%22%29.replace%28%22%5D%22%2C%20%22%7D%22%29%29%3B%0A%20%20%20%20%7D%0A%7D%0A&mode=display&py=java)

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

▶ [Step through this code in the Java visualizer](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Demo%20%7B%0A%20%20%20%20static%20int%20mystery%28int%20n%29%20%7B%0A%20%20%20%20%20%20%20%20if%20%28n%20%3C%2010%29%20return%20n%3B%0A%20%20%20%20%20%20%20%20return%20mystery%28n%20%2F%2010%29%20%2B%20n%20%25%2010%3B%0A%20%20%20%20%7D%0A%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20System.out.println%28mystery%284052%29%29%3B%0A%20%20%20%20%7D%0A%7D%0A&mode=display&py=java)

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

▶ [Step through this code in the Java visualizer](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Demo%20%7B%0A%20%20%20%20static%20String%20go%28String%20s%29%20%7B%0A%20%20%20%20%20%20%20%20if%20%28s.length%28%29%20%3D%3D%200%29%20return%20%22%22%3B%0A%20%20%20%20%20%20%20%20return%20s.substring%280%2C%201%29%20%2B%20go%28s.substring%281%29%29%20%2B%20s.substring%280%2C%201%29%3B%0A%20%20%20%20%7D%0A%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20System.out.println%28go%28%22ab%22%29%29%3B%0A%20%20%20%20%7D%0A%7D%0A&mode=display&py=java)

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

▶ [Step through this code in the Java visualizer](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Demo%20%7B%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20int%5B%5D%5B%5D%20m%20%3D%20new%20int%5B3%5D%5B5%5D%3B%0A%20%20%20%20%20%20%20%20System.out.println%28m.length%20%2B%20m%5B0%5D.length%29%3B%0A%20%20%20%20%7D%0A%7D%0A&mode=display&py=java)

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
