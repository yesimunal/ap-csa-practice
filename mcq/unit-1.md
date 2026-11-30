# Unit 1 – Multiple-Choice Practice

10 questions in the style of the AP exam (4 answer choices each). Allow about **2 minutes per question** (the real exam: 42 questions in 90 minutes).

**How to use:** answer every question on paper first, tracing code by hand. Then open the answers. For every question you miss, re-read the lesson topic listed next to it.

Lesson: [Unit 1](../lessons/unit-1.md)

---

### Question 1

What is printed?

```java
System.out.println(17 / 5 * 2.0 + 17 % 5);
```

- **(A)** 8.0
- **(B)** 8.8
- **(C)** 9.0
- **(D)** 6.8

<details><summary>Show answer</summary>

**Answer: (A)**. `17 / 5` is integer division = 3. `3 * 2.0` = 6.0. `17 % 5` = 2. 6.0 + 2 = 8.0.

▶ [Step through this code in the Java visualizer](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Demo%20%7B%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20System.out.println%2817%20%2F%205%20*%202.0%20%2B%2017%20%25%205%29%3B%0A%20%20%20%20%7D%0A%7D%0A&mode=display&py=java)

Topic: [1.3](../lessons/unit-1.md#13-expressions-and-output)

</details>

---

### Question 2

What is printed?

```java
System.out.println(1 + 2 + "3" + 4 + 5);
```

- **(A)** 15
- **(B)** 3345
- **(C)** 12345
- **(D)** 339

<details><summary>Show answer</summary>

**Answer: (B)**. Left to right: 1 + 2 = 3 (numbers), then `3 + "3"` = "33", then "334", then "3345".

▶ [Step through this code in the Java visualizer](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Demo%20%7B%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20System.out.println%281%20%2B%202%20%2B%20%223%22%20%2B%204%20%2B%205%29%3B%0A%20%20%20%20%7D%0A%7D%0A&mode=display&py=java)

Topic: [1.3](../lessons/unit-1.md#13-expressions-and-output)

</details>

---

### Question 3

What is printed?

```java
double d = 9.7;
int a = (int) d;
int b = (int) (d + 0.5);
System.out.println(a + " " + b);
```

- **(A)** 9 10
- **(B)** 10 10
- **(C)** 9 9
- **(D)** 9.7 10

<details><summary>Show answer</summary>

**Answer: (A)**. Casting to `int` truncates: `(int) 9.7` is 9. Adding 0.5 first rounds: `(int) 10.2` is 10.

▶ [Step through this code in the Java visualizer](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Demo%20%7B%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20double%20d%20%3D%209.7%3B%0A%20%20%20%20%20%20%20%20int%20a%20%3D%20%28int%29%20d%3B%0A%20%20%20%20%20%20%20%20int%20b%20%3D%20%28int%29%20%28d%20%2B%200.5%29%3B%0A%20%20%20%20%20%20%20%20System.out.println%28a%20%2B%20%22%20%22%20%2B%20b%29%3B%0A%20%20%20%20%7D%0A%7D%0A&mode=display&py=java)

Topic: [1.5](../lessons/unit-1.md#15-casting-and-range-of-variables)

</details>

---

### Question 4

Which expression produces a random integer from 10 to 20, **inclusive**?

- **(A)** `(int) (Math.random() * 20) + 10`
- **(B)** `(int) (Math.random() * 11) + 10`
- **(C)** `(int) Math.random() * 11 + 10`
- **(D)** `(int) (Math.random() * 10) + 11`

<details><summary>Show answer</summary>

**Answer: (B)**. There are 20 − 10 + 1 = 11 possible values, so multiply by 11 and add the minimum 10. In option C the cast applies only to `Math.random()`, which is always 0.

Topic: [1.11](../lessons/unit-1.md#111-math-class)

</details>

---

### Question 5

What is printed?

```java
String s = "programming";
System.out.println(s.substring(3, 7));
```

- **(A)** gram
- **(B)** gramm
- **(C)** ogra
- **(D)** ram

<details><summary>Show answer</summary>

**Answer: (A)**. `substring(3, 7)` returns indexes 3, 4, 5, 6: g, r, a, m.

▶ [Step through this code in the Java visualizer](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Demo%20%7B%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20String%20s%20%3D%20%22programming%22%3B%0A%20%20%20%20%20%20%20%20System.out.println%28s.substring%283%2C%207%29%29%3B%0A%20%20%20%20%7D%0A%7D%0A&mode=display&py=java)

Topic: [1.15](../lessons/unit-1.md#115-string-manipulation)

</details>

---

### Question 6

What is printed?

```java
String s = "banana";
System.out.println(s.indexOf("na") + s.indexOf("x"));
```

- **(A)** 1
- **(B)** 2
- **(C)** -1
- **(D)** 3

<details><summary>Show answer</summary>

**Answer: (A)**. `"banana".indexOf("na")` is 2 (first match). `indexOf("x")` is −1 (not found). 2 + (−1) = 1.

▶ [Step through this code in the Java visualizer](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Demo%20%7B%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20String%20s%20%3D%20%22banana%22%3B%0A%20%20%20%20%20%20%20%20System.out.println%28s.indexOf%28%22na%22%29%20%2B%20s.indexOf%28%22x%22%29%29%3B%0A%20%20%20%20%7D%0A%7D%0A&mode=display&py=java)

Topic: [1.15](../lessons/unit-1.md#115-string-manipulation)

</details>

---

### Question 7

What is printed?

```java
String a = "java";
a.toUpperCase();
String b = a + a.length();
System.out.println(b);
```

- **(A)** JAVA4
- **(B)** java4
- **(C)** JAVA 4
- **(D)** Nothing; a compile error occurs

<details><summary>Show answer</summary>

**Answer: (B)**. Strings are immutable. `a.toUpperCase()` returns a new String, but the result is not stored, so `a` is still "java".

▶ [Step through this code in the Java visualizer](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Demo%20%7B%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20String%20a%20%3D%20%22java%22%3B%0A%20%20%20%20%20%20%20%20a.toUpperCase%28%29%3B%0A%20%20%20%20%20%20%20%20String%20b%20%3D%20a%20%2B%20a.length%28%29%3B%0A%20%20%20%20%20%20%20%20System.out.println%28b%29%3B%0A%20%20%20%20%7D%0A%7D%0A&mode=display&py=java)

Topic: [1.15](../lessons/unit-1.md#115-string-manipulation)

</details>

---

### Question 8

What is printed?

```java
int x = Integer.MAX_VALUE;
x++;
System.out.println(x == Integer.MIN_VALUE);
```

- **(A)** true
- **(B)** false
- **(C)** An `ArithmeticException` is thrown
- **(D)** Nothing; a compile error occurs

<details><summary>Show answer</summary>

**Answer: (A)**. Adding 1 to `Integer.MAX_VALUE` overflows and wraps around to `Integer.MIN_VALUE`. No error is reported.

▶ [Step through this code in the Java visualizer](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Demo%20%7B%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20int%20x%20%3D%20Integer.MAX_VALUE%3B%0A%20%20%20%20%20%20%20%20x%2B%2B%3B%0A%20%20%20%20%20%20%20%20System.out.println%28x%20%3D%3D%20Integer.MIN_VALUE%29%3B%0A%20%20%20%20%7D%0A%7D%0A&mode=display&py=java)

Topic: [1.5](../lessons/unit-1.md#15-casting-and-range-of-variables)

</details>

---

### Question 9

Which of the following causes a **run-time** error?

- **(A)** A missing semicolon
- **(B)** `int n = 5 / 0;`
- **(C)** Writing `<` where `<=` was intended
- **(D)** Misspelling a variable name

<details><summary>Show answer</summary>

**Answer: (B)**. Integer division by zero throws an `ArithmeticException` while the program runs. A and D are compile-time errors; C is a logic error.

Topic: [1.1](../lessons/unit-1.md#11-introduction-to-algorithms-programming-and-compilers)

</details>

---

### Question 10

`Rectangle` has a constructor `Rectangle(int width, int height)` and a method `getArea()`. What is printed?

```java
Rectangle r1 = new Rectangle(2, 3);
Rectangle r2 = r1;
r1 = new Rectangle(5, 5);
System.out.println(r2.getArea());
```

- **(A)** 6
- **(B)** 25
- **(C)** 0
- **(D)** A `NullPointerException` is thrown

<details><summary>Show answer</summary>

**Answer: (A)**. `r2` refers to the original 2×3 rectangle. Assigning a new object to `r1` does not change what `r2` refers to.

▶ [Step through this code in the Java visualizer](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Demo%20%7B%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20Rectangle%20r1%20%3D%20new%20Rectangle%282%2C%203%29%3B%0A%20%20%20%20%20%20%20%20Rectangle%20r2%20%3D%20r1%3B%0A%20%20%20%20%20%20%20%20r1%20%3D%20new%20Rectangle%285%2C%205%29%3B%0A%20%20%20%20%20%20%20%20System.out.println%28r2.getArea%28%29%29%3B%0A%20%20%20%20%7D%0A%7D%0A%0Aclass%20Rectangle%20%7B%0A%20%20%20%20int%20w%2C%20h%3B%0A%20%20%20%20Rectangle%28int%20w%2C%20int%20h%29%20%7B%0A%20%20%20%20%20%20%20%20this.w%20%3D%20w%3B%0A%20%20%20%20%20%20%20%20this.h%20%3D%20h%3B%0A%20%20%20%20%7D%0A%20%20%20%20int%20getArea%28%29%20%7B%0A%20%20%20%20%20%20%20%20return%20w%20*%20h%3B%0A%20%20%20%20%7D%0A%7D%0A&mode=display&py=java)

Topic: [1.13](../lessons/unit-1.md#113-object-creation-and-storage-instantiation)

</details>

---
