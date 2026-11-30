# Unit 3 – Multiple-Choice Practice

10 questions in the style of the AP exam (4 answer choices each). Allow about **2 minutes per question** (the real exam: 42 questions in 90 minutes).

**How to use:** answer every question on paper first, tracing code by hand. Then open the answers. For every question you miss, re-read the lesson topic listed next to it.

Lesson: [Unit 3](../lessons/unit-3.md)

---

### Question 1

Which is a correct constructor header for a class named `Car`?

- **(A)** `public Car(String model)`
- **(B)** `public void Car(String model)`
- **(C)** `public Car void(String model)`
- **(D)** `public static Car(String model)`

<details><summary>Show answer</summary>

**Answer: (A)**. A constructor has the same name as the class and no return type, not even `void`.

Topic: [3.4](../lessons/unit-3.md#34-constructors)

</details>

---

### Question 2

What is printed?

```java
public class Box {
    private int size;

    public Box(int size) {
        size = size;
    }

    public int getSize() {
        return size;
    }
}

// in another class:
System.out.println(new Box(5).getSize());
```

- **(A)** 5
- **(B)** 0
- **(C)** Nothing; a compile error occurs
- **(D)** null

<details><summary>Show answer</summary>

**Answer: (B)**. Inside the constructor, `size = size;` assigns the parameter to itself. The instance variable keeps its default value 0. The fix is `this.size = size;`.

Topic: [3.9](../lessons/unit-3.md#39-this-keyword)

</details>

---

### Question 3

What is printed?

```java
public class Ticket {
    private static int sold = 0;
    private int number;

    public Ticket() {
        sold++;
        number = sold;
    }

    public int getNumber() { return number; }
    public static int getSold() { return sold; }
}

// in another class:
Ticket a = new Ticket();
Ticket b = new Ticket();
Ticket c = new Ticket();
System.out.println(a.getNumber() + " " + Ticket.getSold());
```

- **(A)** 1 3
- **(B)** 3 3
- **(C)** 1 1
- **(D)** 0 3

<details><summary>Show answer</summary>

**Answer: (A)**. `sold` is static, shared by all tickets. Ticket `a` was the first, so its number is 1. After three tickets, `sold` is 3.

Topic: [3.7](../lessons/unit-3.md#37-class-variables-and-methods)

</details>

---

### Question 4

A class has an instance variable `private int score;`. Which statement about the method `public static int doubled() { return score * 2; }` is true?

- **(A)** It compiles and returns twice the score
- **(B)** It causes a compile error because a static method cannot access an instance variable
- **(C)** It compiles but always returns 0
- **(D)** It causes a run-time error

<details><summary>Show answer</summary>

**Answer: (B)**. A static method belongs to the class, not to an object, so there is no `score` for it to use.

Topic: [3.7](../lessons/unit-3.md#37-class-variables-and-methods)

</details>

---

### Question 5

`Counter` has a method `add(int n)` that increases its value by `n`, and `getValue()`. A new Counter has value 0. What is printed?

```java
public static void change(Counter c, int n) {
    c.add(5);
    n = n + 5;
}

// in main:
Counter k = new Counter();
int x = 0;
change(k, x);
System.out.println(k.getValue() + " " + x);
```

- **(A)** 5 0
- **(B)** 5 5
- **(C)** 0 0
- **(D)** 0 5

<details><summary>Show answer</summary>

**Answer: (A)**. The method gets a copy of the reference, so `c.add(5)` changes the same Counter object. `n` is a copy of the int, so changing it does not affect `x`.

Topic: [3.6](../lessons/unit-3.md#36-methods-passing-and-returning-references-of-an-object)

</details>

---

### Question 6

What is the main reason instance variables are declared `private`?

- **(A)** So the program runs faster
- **(B)** So other classes can only access or change the data through the class's methods
- **(C)** So the variables do not need to be initialized
- **(D)** So the variables can be used in static methods

<details><summary>Show answer</summary>

**Answer: (B)**. This is encapsulation: the class controls how its data is read and changed.

Topic: [3.3](../lessons/unit-3.md#33-anatomy-of-a-class)

</details>

---

### Question 7

What is the result of compiling this class?

```java
public class Demo {
    private int a = 1;

    public void m1() {
        int b = 2;
    }

    public int m2() {
        return a + b;
    }
}
```

- **(A)** It compiles; `m2` returns 3
- **(B)** It compiles; `m2` returns 1
- **(C)** A compile error occurs because `b` is not in scope in `m2`
- **(D)** A compile error occurs because `a` is private

<details><summary>Show answer</summary>

**Answer: (C)**. `b` is a local variable of `m1`. It exists only inside `m1`.

Topic: [3.8](../lessons/unit-3.md#38-scope-and-access)

</details>

---

### Question 8

What is printed?

```java
public class Pet {
    private String name;
    private int age;

    public Pet(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String toString() {
        return name + "(" + age + ")";
    }
}

// in another class:
Pet p = new Pet("Tom", 3);
System.out.println("Pet: " + p);
```

- **(A)** Pet: Tom(3)
- **(B)** Pet: p
- **(C)** Pet: Tom 3
- **(D)** Nothing; a compile error occurs

<details><summary>Show answer</summary>

**Answer: (A)**. String concatenation with an object calls its `toString()` method automatically.

Topic: [3.5](../lessons/unit-3.md#35-methods-how-to-write-them)

</details>

---

### Question 9

Which method header is most likely an **accessor**?

- **(A)** `public void setName(String n)`
- **(B)** `public double getBalance()`
- **(C)** `public void deposit(double amt)`
- **(D)** `public Account(String owner)`

<details><summary>Show answer</summary>

**Answer: (B)**. An accessor returns information about the object without changing it. A and C are mutators; D is a constructor.

Topic: [3.5](../lessons/unit-3.md#35-methods-how-to-write-them)

</details>

---

### Question 10

`Point` has a constructor `Point(int x, int y)`, a method `getX()`, and the method below. What is printed?

```java
public Point moved(int dx) {
    return new Point(x + dx, y);
}

// in main:
Point p = new Point(1, 2);
Point q = p.moved(3);
System.out.println(p.getX() + " " + q.getX());
```

- **(A)** 1 4
- **(B)** 4 4
- **(C)** 1 1
- **(D)** 4 1

<details><summary>Show answer</summary>

**Answer: (A)**. `moved` returns a new Point; `p` is not changed.

Topic: [3.6](../lessons/unit-3.md#36-methods-passing-and-returning-references-of-an-object)

</details>

---
