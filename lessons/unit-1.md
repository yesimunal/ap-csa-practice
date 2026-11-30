# Unit 1 – Using Objects and Methods

**Exam weight:** 15–25% of the multiple-choice section.
**After this unit you can:** write expressions, store values in variables, call methods, create objects and work with `String`s.

Read each topic, type the examples into a Java file and run them, then do the matching exercise. Each topic ends with **Exam traps**: these are the mistakes the multiple-choice questions are designed to catch.

---

## 1.1 Introduction to Algorithms, Programming, and Compilers

An **algorithm** is a step-by-step process that solves a problem. A **program** is an algorithm written in a programming language. Java source code (`.java`) is translated by the **compiler** (`javac`) into bytecode (`.class`), which the Java Virtual Machine runs (`java`).

There are three kinds of errors:

| Error | When it is found | Example |
|---|---|---|
| **Syntax / compile-time** | by the compiler, before running | missing `;`, misspelled keyword, wrong type |
| **Run-time (exception)** | while the program runs, it crashes | dividing an `int` by zero, index out of bounds, calling a method on `null` |
| **Logic** | never reported, the output is just wrong | using `<` instead of `<=` |

Every Java program needs a class, and the program starts in `main`:

```java
public class Hello {
    public static void main(String[] args) {
        System.out.println("Hello, AP CSA!");
    }
}
```

**Exam traps:** a logic error does *not* produce an error message. Integer division by zero throws `ArithmeticException`; double division by zero does not (it gives `Infinity`).

---

## 1.2 Variables and Data Types

A **variable** is a named storage location with a type. AP CSA uses three **primitive types**:

| Type | Stores | Examples |
|---|---|---|
| `int` | whole numbers | `0`, `-12`, `2026` |
| `double` | decimal numbers | `3.14`, `-0.5`, `2.0` |
| `boolean` | `true` / `false` | `true` |

Everything else (like `String`) is a **reference type**: the variable stores a reference (address) to an object.

```java
int age = 16;
double gpa = 3.85;
boolean passed = true;
String name = "Ada";
final int MAX_SCORE = 100;   // final = constant, cannot be changed
```

**Exam traps:** a variable must be declared before it is used. `final` variables cannot be reassigned (compile error). A local variable has no default value; you must assign one before reading it.

---

## 1.3 Expressions and Output

Arithmetic operators: `+  -  *  /  %`. Precedence: `*  /  %` before `+  -`, left to right. Use parentheses to change the order.

**Integer division drops the decimal part.** If *both* operands are `int`, the result is an `int`.

```java
System.out.println(7 / 2);     // 3
System.out.println(7 / 2.0);   // 3.5
System.out.println(7 % 2);     // 1   (remainder)
System.out.println(-7 / 2);    // -3  (truncates toward zero)
System.out.println(2 + 3 * 4); // 14
```

`%` is great for: checking even/odd (`n % 2 == 0`), getting the last digit (`n % 10`), wrapping around (`i % length`).

Output: `System.out.print` stays on the same line; `System.out.println` moves to a new line afterwards. Escape sequences: `\n` new line, `\"` quote, `\\` backslash.

String concatenation goes **left to right**:

```java
System.out.println(1 + 2 + "3");   // "33"
System.out.println("1" + 2 + 3);   // "123"
System.out.println("1" + (2 + 3)); // "15"
```

**Exam traps:** `5 / 2 * 2.0` is `4.0`, not `5.0` (5/2 happens first and gives 2). `"" + 1 + 2` is `"12"`.



▶ **Step through:** [integer division, `%` and String concatenation](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Demo%20%7B%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20int%20a%20%3D%207%20%2F%202%3B%0A%20%20%20%20%20%20%20%20double%20b%20%3D%207%20%2F%202.0%3B%0A%20%20%20%20%20%20%20%20int%20c%20%3D%207%20%25%202%3B%0A%20%20%20%20%20%20%20%20String%20s1%20%3D%201%20%2B%202%20%2B%20%223%22%3B%0A%20%20%20%20%20%20%20%20String%20s2%20%3D%20%221%22%20%2B%202%20%2B%203%3B%0A%20%20%20%20%20%20%20%20System.out.println%28a%20%2B%20%22%20%22%20%2B%20b%20%2B%20%22%20%22%20%2B%20c%29%3B%0A%20%20%20%20%20%20%20%20System.out.println%28s1%20%2B%20%22%20%22%20%2B%20s2%29%3B%0A%20%20%20%20%7D%0A%7D&mode=display&py=java) — watch every variable change, one line at a time.

---

## 1.4 Assignment Statements and Input

`=` assigns: the right side is evaluated first, then stored in the variable on the left.

```java
int x = 5;
x = x + 3;   // x is now 8
```

Reading input with `Scanner`:

```java
import java.util.Scanner;

Scanner in = new Scanner(System.in);
int n = in.nextInt();          // reads an int
double d = in.nextDouble();    // reads a double
String word = in.next();       // reads one word
String line = in.nextLine();   // reads the rest of the line
```

**Exercise:** [1.04 Input and Casting](../exercises/unit-1-using-objects-and-methods/1.04-input-and-casting)

---

## 1.5 Casting and Range of Variables

**Casting** converts a value to another type.

```java
double d = 7.9;
int i = (int) d;              // 7  (truncates, does NOT round)
double avg = (double) 7 / 2;  // 3.5 (cast happens before the division)
double bad = (double) (7 / 2);// 3.0 (division already happened)
int rounded = (int) (d + 0.5);// 8  (rounds a positive number)
int roundedNeg = (int) (-2.5 - 0.5); // -3 (rounds a negative number)
```

`int` → `double` happens automatically (widening). `double` → `int` needs a cast.

An `int` has a limited range: `Integer.MIN_VALUE` (−2,147,483,648) to `Integer.MAX_VALUE` (2,147,483,647). Going past the limit causes **overflow**: `Integer.MAX_VALUE + 1` becomes `Integer.MIN_VALUE`.

`double` values are approximations: `0.1 + 0.2` is not exactly `0.3`. Avoid `==` with doubles.

**Exam traps:** `(int) 3.99` is `3`. `(double) (a / b)` with ints still does integer division.



▶ **Step through:** [casting and rounding](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Demo%20%7B%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20double%20d%20%3D%207.9%3B%0A%20%20%20%20%20%20%20%20int%20truncated%20%3D%20%28int%29%20d%3B%0A%20%20%20%20%20%20%20%20int%20rounded%20%3D%20%28int%29%20%28d%20%2B%200.5%29%3B%0A%20%20%20%20%20%20%20%20double%20good%20%3D%20%28double%29%207%20%2F%202%3B%0A%20%20%20%20%20%20%20%20double%20bad%20%3D%20%28double%29%20%287%20%2F%202%29%3B%0A%20%20%20%20%20%20%20%20int%20big%20%3D%20Integer.MAX_VALUE%3B%0A%20%20%20%20%20%20%20%20big%2B%2B%3B%0A%20%20%20%20%20%20%20%20System.out.println%28truncated%20%2B%20%22%20%22%20%2B%20rounded%20%2B%20%22%20%22%20%2B%20good%20%2B%20%22%20%22%20%2B%20bad%20%2B%20%22%20%22%20%2B%20big%29%3B%0A%20%20%20%20%7D%0A%7D&mode=display&py=java) — watch every variable change, one line at a time.

---

## 1.6 Compound Assignment Operators

| Statement | Same as |
|---|---|
| `x += 5;` | `x = x + 5;` |
| `x -= 2;` | `x = x - 2;` |
| `x *= 3;` | `x = x * 3;` |
| `x /= 2;` | `x = x / 2;` |
| `x %= 4;` | `x = x % 4;` |
| `x++;` | `x = x + 1;` |
| `x--;` | `x = x - 1;` |

The AP exam only uses `x++` and `x--` as standalone statements, never inside other expressions.

**Exam traps:** for an `int x`, `x /= 2` does integer division.

**Exercise:** [1.02 Time Calculator](../exercises/unit-1-using-objects-and-methods/1.02-expressions) covers 1.1–1.3.

---

## 1.7 Application Program Interface (API) and Libraries

A **library** is a collection of classes you can use without writing them. An **API** is the documentation that tells you what those classes and methods do and how to call them. The `java.lang` package (`String`, `Math`, `Integer`, `Double`) is available automatically; others need an `import`:

```java
import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
```

On the exam you get the **Java Quick Reference**, a list of the library methods you may use. Read it before the exam so you know what is on it. See the [Quick Reference summary](quick-reference.md).

---

## 1.8 Documentation with Comments

```java
// single-line comment

/* multi-line
   comment */

/**
 * Javadoc comment: describes a method.
 * @param n the number to check, n >= 0
 * @return true if n is even
 */
```

- A **precondition** is something that must be true *before* a method is called (e.g. "`n >= 0`"). The method does not need to check it.
- A **postcondition** is something that is true *after* the method runs (e.g. "the array is sorted").

**Exam traps:** on FRQs you may assume preconditions are met; you do not have to check them.

---

## 1.9 Method Signatures

A method **signature** is its name plus its parameter list. The header also shows the return type:

```java
public static double average(int a, int b)
//            return type  name    parameters
```

- A `void` method does not return a value.
- A non-void method must `return` a value of its return type.
- **Arguments** are the values you pass in; **parameters** are the variables that receive them.
- Java uses **pass by value**: the method gets a copy of each argument.
- **Overloading:** several methods may share a name if their parameter lists differ (number, types, or order of types).

```java
public static int max(int a, int b) { ... }
public static double max(double a, double b) { ... }  // overload
```

**Exam traps:** changing a primitive parameter inside a method does not change the caller's variable. Two methods that differ *only* in return type are not valid overloads.

---

## 1.10 Calling Class Methods

A **class method** is declared `static` and is called with the class name:

```java
double r = Math.sqrt(16);           // 4.0
int big = Integer.MAX_VALUE;
double avg = Temperature.celsiusToFahrenheit(20);
```

Inside the same class you can call it by name alone: `celsiusToFahrenheit(20)`.

**Exercise:** [1.09 Temperature](../exercises/unit-1-using-objects-and-methods/1.09-temperature) covers 1.7–1.10.

---

## 1.11 Math Class

All `Math` methods are `static`:

| Method | Returns |
|---|---|
| `Math.abs(x)` | absolute value (`int` or `double`) |
| `Math.pow(base, exp)` | `double` |
| `Math.sqrt(x)` | `double` |
| `Math.random()` | a `double` with `0.0 <= value < 1.0` |

**Random integer in a range** `[min, max]` inclusive — memorize this:

```java
int r = (int) (Math.random() * (max - min + 1)) + min;
```

Example: a die roll is `(int) (Math.random() * 6) + 1`.

**Exam traps:** `Math.random()` never returns `1.0`. `(int) Math.random() * 6` is always `0` (the cast happens before the multiplication).

**Exercise:** [1.11 Math Class](../exercises/unit-1-using-objects-and-methods/1.11-math-class)

---

## 1.12 Objects: Instances of Classes

A **class** is a blueprint; an **object** is one thing built from it. A class defines **attributes** (data, stored in instance variables) and **behaviors** (methods). Each object has its own copy of the instance variables.

Think of `Rectangle` as the blueprint and `new Rectangle(3, 4)` as one actual rectangle.

---

## 1.13 Object Creation and Storage (Instantiation)

```java
Rectangle r = new Rectangle(3, 4);   // calls the constructor
Rectangle s = r;                      // s and r refer to the SAME object
Rectangle t = null;                   // t refers to no object
```

- `new` calls a **constructor**, which sets up the new object.
- A variable of a reference type stores a **reference**, not the object itself.
- `null` means "no object". Calling a method on `null` throws `NullPointerException`.

**Exam traps:** after `s = r`, changing the object through `s` is visible through `r` (they are **aliases**).



▶ **Step through:** [two variables referring to the same object (aliasing)](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Demo%20%7B%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20Rectangle%20r%20%3D%20new%20Rectangle%283%2C%204%29%3B%0A%20%20%20%20%20%20%20%20Rectangle%20s%20%3D%20r%3B%0A%20%20%20%20%20%20%20%20s.setWidth%2810%29%3B%0A%20%20%20%20%20%20%20%20System.out.println%28r.getArea%28%29%29%3B%0A%20%20%20%20%20%20%20%20r%20%3D%20new%20Rectangle%281%2C%201%29%3B%0A%20%20%20%20%20%20%20%20System.out.println%28s.getArea%28%29%29%3B%0A%20%20%20%20%7D%0A%7D%0A%0Aclass%20Rectangle%20%7B%0A%20%20%20%20private%20int%20width%3B%0A%20%20%20%20private%20int%20height%3B%0A%0A%20%20%20%20public%20Rectangle%28int%20w%2C%20int%20h%29%20%7B%0A%20%20%20%20%20%20%20%20width%20%3D%20w%3B%0A%20%20%20%20%20%20%20%20height%20%3D%20h%3B%0A%20%20%20%20%7D%0A%0A%20%20%20%20public%20void%20setWidth%28int%20w%29%20%7B%0A%20%20%20%20%20%20%20%20width%20%3D%20w%3B%0A%20%20%20%20%7D%0A%0A%20%20%20%20public%20int%20getArea%28%29%20%7B%0A%20%20%20%20%20%20%20%20return%20width%20*%20height%3B%0A%20%20%20%20%7D%0A%7D&mode=display&py=java) — watch every variable change, one line at a time.

---

## 1.14 Calling Instance Methods

An **instance method** is called on an object with the dot operator:

```java
int area = r.getArea();
```

Instance methods use and change that particular object's data.

**Exercise:** [1.12 Using Objects](../exercises/unit-1-using-objects-and-methods/1.12-objects) covers 1.12–1.14.

---

## 1.15 String Manipulation

`String` objects are **immutable**: methods return a new String, they never change the original. Indexes start at **0**; the last index is `length() - 1`.

| Method | Returns | Example with `s = "computer"` |
|---|---|---|
| `s.length()` | number of characters | `8` |
| `s.substring(a, b)` | characters from index `a` to `b - 1` | `s.substring(0, 3)` → `"com"` |
| `s.substring(a)` | from `a` to the end | `s.substring(5)` → `"ter"` |
| `s.indexOf(str)` | first index of `str`, or `-1` | `s.indexOf("put")` → `3` |
| `s.equals(other)` | `true` if same characters | |
| `s.compareTo(other)` | negative / 0 / positive (alphabetical order) | `"apple".compareTo("banana")` < 0 |
| `s.toUpperCase()`, `s.toLowerCase()` | new String | |

**Always compare Strings with `.equals`, never `==`.** `==` checks whether two references point to the same object.

```java
String a = "hi";
String b = new String("hi");
System.out.println(a == b);       // false
System.out.println(a.equals(b));  // true
```

Getting one character as a String: `s.substring(i, i + 1)`.

**Exam traps:** `s.substring(s.length())` is `""` (legal); `s.substring(s.length() + 1)` throws `StringIndexOutOfBoundsException`. Calling `s.toUpperCase()` without storing the result does nothing.



▶ **Step through:** [String methods](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Demo%20%7B%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20String%20s%20%3D%20%22computer%22%3B%0A%20%20%20%20%20%20%20%20int%20len%20%3D%20s.length%28%29%3B%0A%20%20%20%20%20%20%20%20String%20part%20%3D%20s.substring%280%2C%203%29%3B%0A%20%20%20%20%20%20%20%20String%20end%20%3D%20s.substring%285%29%3B%0A%20%20%20%20%20%20%20%20int%20pos%20%3D%20s.indexOf%28%22put%22%29%3B%0A%20%20%20%20%20%20%20%20String%20upper%20%3D%20s.toUpperCase%28%29%3B%0A%20%20%20%20%20%20%20%20System.out.println%28len%20%2B%20%22%20%22%20%2B%20part%20%2B%20%22%20%22%20%2B%20end%20%2B%20%22%20%22%20%2B%20pos%20%2B%20%22%20%22%20%2B%20upper%20%2B%20%22%20%22%20%2B%20s%29%3B%0A%20%20%20%20%7D%0A%7D&mode=display&py=java) — watch every variable change, one line at a time.

**Exercise:** [1.15 String Methods](../exercises/unit-1-using-objects-and-methods/1.15-strings)

---

## Unit 1 checklist

- [ ] I can predict the result of integer division and `%`.
- [ ] I can cast correctly and round a `double`.
- [ ] I can write a random-number expression for any range.
- [ ] I can explain the difference between a class and an object, and between `==` and `.equals`.
- [ ] I can use `substring`, `indexOf`, `length`, `compareTo` without looking them up.
- [ ] I finished all 6 Unit 1 exercises and the [Unit 1 MCQ set](../mcq/unit-1.md).
