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

▶ [Step through this code in the Java visualizer](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Demo%20%7B%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20System.out.println%28new%20Box%285%29.getSize%28%29%29%3B%0A%20%20%20%20%7D%0A%7D%0A%0Aclass%20Box%20%7B%0A%20%20%20%20private%20int%20size%3B%0A%0A%20%20%20%20public%20Box%28int%20size%29%20%7B%0A%20%20%20%20%20%20%20%20size%20%3D%20size%3B%0A%20%20%20%20%7D%0A%0A%20%20%20%20public%20int%20getSize%28%29%20%7B%0A%20%20%20%20%20%20%20%20return%20size%3B%0A%20%20%20%20%7D%0A%7D%0A&mode=display&py=java)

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

▶ [Step through this code in the Java visualizer](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Demo%20%7B%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20Ticket%20a%20%3D%20new%20Ticket%28%29%3B%0A%20%20%20%20%20%20%20%20Ticket%20b%20%3D%20new%20Ticket%28%29%3B%0A%20%20%20%20%20%20%20%20Ticket%20c%20%3D%20new%20Ticket%28%29%3B%0A%20%20%20%20%20%20%20%20System.out.println%28a.getNumber%28%29%20%2B%20%22%20%22%20%2B%20Ticket.getSold%28%29%29%3B%0A%20%20%20%20%7D%0A%7D%0A%0Aclass%20Ticket%20%7B%0A%20%20%20%20private%20static%20int%20sold%20%3D%200%3B%0A%20%20%20%20private%20int%20number%3B%0A%0A%20%20%20%20public%20Ticket%28%29%20%7B%0A%20%20%20%20%20%20%20%20sold%2B%2B%3B%0A%20%20%20%20%20%20%20%20number%20%3D%20sold%3B%0A%20%20%20%20%7D%0A%0A%20%20%20%20public%20int%20getNumber%28%29%20%7B%20return%20number%3B%20%7D%0A%20%20%20%20public%20static%20int%20getSold%28%29%20%7B%20return%20sold%3B%20%7D%0A%7D%0A&mode=display&py=java)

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

▶ [Step through this code in the Java visualizer](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Demo%20%7B%0A%20%20%20%20public%20static%20void%20change%28Counter%20c%2C%20int%20n%29%20%7B%0A%20%20%20%20%20%20%20%20c.add%285%29%3B%0A%20%20%20%20%20%20%20%20n%20%3D%20n%20%2B%205%3B%0A%20%20%20%20%7D%0A%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20Counter%20k%20%3D%20new%20Counter%28%29%3B%0A%20%20%20%20%20%20%20%20int%20x%20%3D%200%3B%0A%20%20%20%20%20%20%20%20change%28k%2C%20x%29%3B%0A%20%20%20%20%20%20%20%20System.out.println%28k.getValue%28%29%20%2B%20%22%20%22%20%2B%20x%29%3B%0A%20%20%20%20%7D%0A%7D%0A%0Aclass%20Counter%20%7B%0A%20%20%20%20private%20int%20v%3B%0A%20%20%20%20public%20void%20add%28int%20n%29%20%7B%0A%20%20%20%20%20%20%20%20v%20%2B%3D%20n%3B%0A%20%20%20%20%7D%0A%20%20%20%20public%20int%20getValue%28%29%20%7B%0A%20%20%20%20%20%20%20%20return%20v%3B%0A%20%20%20%20%7D%0A%7D%0A&mode=display&py=java)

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

▶ [Step through this code in the Java visualizer](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Demo%20%7B%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20Pet%20p%20%3D%20new%20Pet%28%22Tom%22%2C%203%29%3B%0A%20%20%20%20%20%20%20%20System.out.println%28%22Pet%3A%20%22%20%2B%20p%29%3B%0A%20%20%20%20%7D%0A%7D%0A%0Aclass%20Pet%20%7B%0A%20%20%20%20private%20String%20name%3B%0A%20%20%20%20private%20int%20age%3B%0A%0A%20%20%20%20public%20Pet%28String%20name%2C%20int%20age%29%20%7B%0A%20%20%20%20%20%20%20%20this.name%20%3D%20name%3B%0A%20%20%20%20%20%20%20%20this.age%20%3D%20age%3B%0A%20%20%20%20%7D%0A%0A%20%20%20%20public%20String%20toString%28%29%20%7B%0A%20%20%20%20%20%20%20%20return%20name%20%2B%20%22%28%22%20%2B%20age%20%2B%20%22%29%22%3B%0A%20%20%20%20%7D%0A%7D%0A&mode=display&py=java)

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

▶ [Step through this code in the Java visualizer](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Demo%20%7B%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20Point%20p%20%3D%20new%20Point%281%2C%202%29%3B%0A%20%20%20%20%20%20%20%20Point%20q%20%3D%20p.moved%283%29%3B%0A%20%20%20%20%20%20%20%20System.out.println%28p.getX%28%29%20%2B%20%22%20%22%20%2B%20q.getX%28%29%29%3B%0A%20%20%20%20%7D%0A%7D%0A%0Aclass%20Point%20%7B%0A%20%20%20%20private%20int%20x%2C%20y%3B%0A%20%20%20%20Point%28int%20x%2C%20int%20y%29%20%7B%0A%20%20%20%20%20%20%20%20this.x%20%3D%20x%3B%0A%20%20%20%20%20%20%20%20this.y%20%3D%20y%3B%0A%20%20%20%20%7D%0A%20%20%20%20int%20getX%28%29%20%7B%0A%20%20%20%20%20%20%20%20return%20x%3B%0A%20%20%20%20%7D%0A%20%20%20%20Point%20moved%28int%20dx%29%20%7B%0A%20%20%20%20%20%20%20%20return%20new%20Point%28x%20%2B%20dx%2C%20y%29%3B%0A%20%20%20%20%7D%0A%7D%0A&mode=display&py=java)

Topic: [3.6](../lessons/unit-3.md#36-methods-passing-and-returning-references-of-an-object)

</details>

---
