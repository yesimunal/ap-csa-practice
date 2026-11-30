# Unit 2 – Multiple-Choice Practice

10 questions in the style of the AP exam (4 answer choices each). Allow about **2 minutes per question** (the real exam: 42 questions in 90 minutes).

**How to use:** answer every question on paper first, tracing code by hand. Then open the answers. For every question you miss, re-read the lesson topic listed next to it.

Lesson: [Unit 2](../lessons/unit-2.md)

---

### Question 1

What is the value of `count` after this code runs?

```java
int count = 0;
for (int i = 3; i <= 15; i += 3) {
    count++;
}
```

- **(A)** 4
- **(B)** 5
- **(C)** 6
- **(D)** 15

<details><summary>Show answer</summary>

**Answer: (B)**. `i` takes the values 3, 6, 9, 12, 15: five iterations.

Topic: [2.8](../lessons/unit-2.md#28-for-loops)

</details>

---

### Question 2

Which expression is equivalent to `!(x > 3 && y <= 5)`?

- **(A)** `x <= 3 || y > 5`
- **(B)** `x < 3 || y > 5`
- **(C)** `x <= 3 && y > 5`
- **(D)** `x > 3 || y <= 5`

<details><summary>Show answer</summary>

**Answer: (A)**. De Morgan: `!(A && B)` is `!A || !B`. `!(x > 3)` is `x <= 3` and `!(y <= 5)` is `y > 5`.

Topic: [2.6](../lessons/unit-2.md#26-comparing-boolean-expressions)

</details>

---

### Question 3

What is the value of `x` after this code runs?

```java
int x = 7;
if (x > 5) {
    x -= 2;
}
if (x > 4) {
    x -= 2;
} else {
    x += 10;
}
```

- **(A)** 3
- **(B)** 5
- **(C)** 15
- **(D)** 13

<details><summary>Show answer</summary>

**Answer: (A)**. 7 > 5, so x becomes 5. Then 5 > 4, so x becomes 3. The two `if` statements are separate, so both are checked.

Topic: [2.3](../lessons/unit-2.md#23-if-statements)

</details>

---

### Question 4

What is the value of `r` after this code runs?

```java
int n = 15;
String r = "";
if (n % 3 == 0) {
    r += "A";
} else if (n % 5 == 0) {
    r += "B";
}
if (n % 15 == 0) {
    r += "C";
}
```

- **(A)** A
- **(B)** AB
- **(C)** AC
- **(D)** ABC

<details><summary>Show answer</summary>

**Answer: (C)**. 15 % 3 == 0, so "A" is added and the `else if` is skipped. The last `if` is separate: 15 % 15 == 0, so "C" is added.

Topic: [2.4](../lessons/unit-2.md#24-nested-if-statements)

</details>

---

### Question 5

What is printed?

```java
int n = 1;
int steps = 0;
while (n < 100) {
    n *= 3;
    steps++;
}
System.out.println(steps + " " + n);
```

- **(A)** 4 81
- **(B)** 5 243
- **(C)** 5 81
- **(D)** 6 243

<details><summary>Show answer</summary>

**Answer: (B)**. n: 1 → 3 → 9 → 27 → 81 → 243. The loop stops when n is no longer < 100, after 5 steps.

Topic: [2.7](../lessons/unit-2.md#27-while-loops)

</details>

---

### Question 6

What is printed?

```java
int a = 0;
int b = 5;
if (a != 0 && b / a > 1) {
    System.out.println("yes");
} else {
    System.out.println("no");
}
```

- **(A)** An `ArithmeticException` is thrown
- **(B)** yes
- **(C)** no
- **(D)** Nothing; a compile error occurs

<details><summary>Show answer</summary>

**Answer: (C)**. `a != 0` is false, so `&&` short-circuits and `b / a` is never evaluated.

Topic: [2.5](../lessons/unit-2.md#25-compound-boolean-expressions)

</details>

---

### Question 7

What is the value of `c` after this code runs?

```java
int c = 0;
for (int i = 0; i < 4; i++) {
    for (int j = i; j < 4; j++) {
        c++;
    }
}
```

- **(A)** 8
- **(B)** 10
- **(C)** 12
- **(D)** 16

<details><summary>Show answer</summary>

**Answer: (B)**. The inner loop runs 4, 3, 2, 1 times: 4 + 3 + 2 + 1 = 10.

Topic: [2.12](../lessons/unit-2.md#212-informal-run-time-analysis)

</details>

---

### Question 8

What is the value of `t` after this code runs?

```java
String s = "level up";
String t = "";
for (int i = 0; i < s.length(); i += 2) {
    t += s.substring(i, i + 1);
}
```

- **(A)** lvlu
- **(B)** ee p
- **(C)** lvl
- **(D)** levelup

<details><summary>Show answer</summary>

**Answer: (A)**. Indexes 0, 2, 4, 6 of "level up" are l, v, l, u.

Topic: [2.10](../lessons/unit-2.md#210-implementing-string-algorithms)

</details>

---

### Question 9

Which loop prints `10 9 8 7 6 5 4 3 2 1 `?

- **(A)** `for (int i = 10; i > 0; i--) { System.out.print(i + " "); }`
- **(B)** `for (int i = 10; i >= 0; i--) { System.out.print(i + " "); }`
- **(C)** `for (int i = 10; i > 1; i--) { System.out.print(i + " "); }`
- **(D)** `for (int i = 0; i < 10; i++) { System.out.print(10 - i - 1 + " "); }`

<details><summary>Show answer</summary>

**Answer: (A)**. B also prints 0, C stops at 2, and D prints 9 down to 0.

Topic: [2.8](../lessons/unit-2.md#28-for-loops)

</details>

---

### Question 10

Which expression is equivalent to `(x > 10) || (x > 10 && y < 0)` for all int values of x and y?

- **(A)** `x > 10`
- **(B)** `y < 0`
- **(C)** `x > 10 && y < 0`
- **(D)** `true`

<details><summary>Show answer</summary>

**Answer: (A)**. If `x > 10` is false, the second part is also false. If it is true, the whole expression is true. So the value depends only on `x > 10`.

Topic: [2.6](../lessons/unit-2.md#26-comparing-boolean-expressions)

</details>

---
