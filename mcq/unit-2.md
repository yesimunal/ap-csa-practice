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

▶ [Step through this code in the Java visualizer](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Demo%20%7B%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20int%20count%20%3D%200%3B%0A%20%20%20%20%20%20%20%20for%20%28int%20i%20%3D%203%3B%20i%20%3C%3D%2015%3B%20i%20%2B%3D%203%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20count%2B%2B%3B%0A%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%20%20%20%20System.out.println%28count%29%3B%0A%20%20%20%20%7D%0A%7D%0A&mode=display&py=java)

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

▶ [Step through this code in the Java visualizer](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Demo%20%7B%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20int%20x%20%3D%207%3B%0A%20%20%20%20%20%20%20%20if%20%28x%20%3E%205%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20x%20-%3D%202%3B%0A%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%20%20%20%20if%20%28x%20%3E%204%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20x%20-%3D%202%3B%0A%20%20%20%20%20%20%20%20%7D%20else%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20x%20%2B%3D%2010%3B%0A%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%20%20%20%20System.out.println%28x%29%3B%0A%20%20%20%20%7D%0A%7D%0A&mode=display&py=java)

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

▶ [Step through this code in the Java visualizer](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Demo%20%7B%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20int%20n%20%3D%2015%3B%0A%20%20%20%20%20%20%20%20String%20r%20%3D%20%22%22%3B%0A%20%20%20%20%20%20%20%20if%20%28n%20%25%203%20%3D%3D%200%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20r%20%2B%3D%20%22A%22%3B%0A%20%20%20%20%20%20%20%20%7D%20else%20if%20%28n%20%25%205%20%3D%3D%200%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20r%20%2B%3D%20%22B%22%3B%0A%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%20%20%20%20if%20%28n%20%25%2015%20%3D%3D%200%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20r%20%2B%3D%20%22C%22%3B%0A%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%20%20%20%20System.out.println%28r%29%3B%0A%20%20%20%20%7D%0A%7D%0A&mode=display&py=java)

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

▶ [Step through this code in the Java visualizer](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Demo%20%7B%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20int%20n%20%3D%201%3B%0A%20%20%20%20%20%20%20%20int%20steps%20%3D%200%3B%0A%20%20%20%20%20%20%20%20while%20%28n%20%3C%20100%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20n%20*%3D%203%3B%0A%20%20%20%20%20%20%20%20%20%20%20%20steps%2B%2B%3B%0A%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%20%20%20%20System.out.println%28steps%20%2B%20%22%20%22%20%2B%20n%29%3B%0A%20%20%20%20%7D%0A%7D%0A&mode=display&py=java)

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

▶ [Step through this code in the Java visualizer](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Demo%20%7B%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20int%20a%20%3D%200%3B%0A%20%20%20%20%20%20%20%20int%20b%20%3D%205%3B%0A%20%20%20%20%20%20%20%20if%20%28a%20!%3D%200%20%26%26%20b%20%2F%20a%20%3E%201%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20System.out.println%28%22yes%22%29%3B%0A%20%20%20%20%20%20%20%20%7D%20else%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20System.out.println%28%22no%22%29%3B%0A%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%7D%0A%7D%0A&mode=display&py=java)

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

▶ [Step through this code in the Java visualizer](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Demo%20%7B%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20int%20c%20%3D%200%3B%0A%20%20%20%20%20%20%20%20for%20%28int%20i%20%3D%200%3B%20i%20%3C%204%3B%20i%2B%2B%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20for%20%28int%20j%20%3D%20i%3B%20j%20%3C%204%3B%20j%2B%2B%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20%20%20%20%20c%2B%2B%3B%0A%20%20%20%20%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%20%20%20%20System.out.println%28c%29%3B%0A%20%20%20%20%7D%0A%7D%0A&mode=display&py=java)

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

▶ [Step through this code in the Java visualizer](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Demo%20%7B%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20String%20s%20%3D%20%22level%20up%22%3B%0A%20%20%20%20%20%20%20%20String%20t%20%3D%20%22%22%3B%0A%20%20%20%20%20%20%20%20for%20%28int%20i%20%3D%200%3B%20i%20%3C%20s.length%28%29%3B%20i%20%2B%3D%202%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20t%20%2B%3D%20s.substring%28i%2C%20i%20%2B%201%29%3B%0A%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%20%20%20%20System.out.println%28t%29%3B%0A%20%20%20%20%7D%0A%7D%0A&mode=display&py=java)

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
