# Unit 2 – Selection and Iteration

**Exam weight:** 25–35% of the multiple-choice section. **FRQ 1 (Methods and Control Structures)** is built almost entirely on this unit.
**After this unit you can:** make decisions with `if`, repeat code with `while` and `for`, and write the standard loop algorithms.

---

## 2.1 Algorithms with Selection and Repetition

Every algorithm is built from three building blocks:

1. **Sequencing:** steps run in order.
2. **Selection:** choose which steps run (`if`).
3. **Repetition (iteration):** repeat steps (`while`, `for`).

Before coding, describe the algorithm in plain steps, then translate it to Java.

---

## 2.2 Boolean Expressions

A boolean expression evaluates to `true` or `false`.

Relational operators: `==  !=  <  <=  >  >=`

```java
int a = 5;
boolean b1 = a > 3;       // true
boolean b2 = a % 2 == 0;  // false
```

**Exam traps:** `=` assigns, `==` compares. For objects (like Strings), `==` compares references; use `.equals`.

---

## 2.3 if Statements

```java
if (score >= 60) {
    System.out.println("Pass");
} else {
    System.out.println("Fail");
}
```

Always use braces `{ }`. Without braces, only the **next single statement** belongs to the `if`:

```java
if (x > 0)
    System.out.println("positive");
    System.out.println("done");   // ALWAYS runs, despite the indentation
```

---

## 2.4 Nested if Statements

A **multi-way selection** (`if / else if / else`) checks conditions top to bottom and runs **only the first** true branch:

```java
if (score >= 90) {
    grade = "A";
} else if (score >= 80) {   // only checked if score < 90
    grade = "B";
} else {
    grade = "C or lower";
}
```

Compare with separate `if` statements, where **every** true condition runs:

```java
if (score >= 90) { grade = "A"; }
if (score >= 80) { grade = "B"; }   // score 95 ends up "B"!
```

**Exam traps:** an `else` belongs to the nearest unmatched `if` (the "dangling else").



▶ **Step through:** [`else if` versus separate `if` statements](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Demo%20%7B%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20int%20score%20%3D%2095%3B%0A%20%20%20%20%20%20%20%20String%20a%20%3D%20%22%22%3B%0A%20%20%20%20%20%20%20%20if%20%28score%20%3E%3D%2090%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20a%20%3D%20%22A%22%3B%0A%20%20%20%20%20%20%20%20%7D%20else%20if%20%28score%20%3E%3D%2080%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20a%20%3D%20%22B%22%3B%0A%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%20%20%20%20String%20b%20%3D%20%22%22%3B%0A%20%20%20%20%20%20%20%20if%20%28score%20%3E%3D%2090%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20b%20%3D%20%22A%22%3B%0A%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%20%20%20%20if%20%28score%20%3E%3D%2080%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20b%20%3D%20%22B%22%3B%0A%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%20%20%20%20System.out.println%28a%20%2B%20%22%20%22%20%2B%20b%29%3B%0A%20%20%20%20%7D%0A%7D&mode=display&py=java) — watch every variable change, one line at a time.

**Exercise:** [2.03 Grades and Leap Years](../exercises/unit-2-selection-and-iteration/2.03-if-statements) covers 2.1–2.4.

---

## 2.5 Compound Boolean Expressions

| Operator | Meaning | True when |
|---|---|---|
| `&&` | AND | both are true |
| `\|\|` | OR | at least one is true |
| `!` | NOT | the operand is false |

Precedence: `!` first, then `&&`, then `||`.

**Short-circuit evaluation:** Java stops as soon as the answer is known.

- `false && anything` → `false`, the right side is **not** evaluated.
- `true || anything` → `true`, the right side is **not** evaluated.

Use this to avoid errors:

```java
if (b != 0 && a % b == 0)       // never divides by zero
if (s != null && s.length() > 0) // never calls a method on null
```

---

## 2.6 Comparing Boolean Expressions

Two expressions are **equivalent** if they give the same result for every input. Check with a truth table or **De Morgan's laws**:

```
!(a && b)  ==  !a || !b
!(a || b)  ==  !a && !b
```

Also: `!(x < 5)` is `x >= 5`, and `!(x == 5)` is `x != 5`.

Example: `!(age >= 13 && age <= 19)` is the same as `age < 13 || age > 19`.

**Exam traps:** when you negate, flip both the operator (`&&` ↔ `||`) **and** each comparison (`<` ↔ `>=`).

**Exercise:** [2.05 Compound Booleans](../exercises/unit-2-selection-and-iteration/2.05-compound-booleans)

---

## 2.7 while Loops

```java
int n = 472;
int sum = 0;
while (n > 0) {
    sum += n % 10;   // last digit
    n /= 10;         // remove last digit
}
// sum is 13
```

- The condition is checked **before** each iteration. If it is false at the start, the body runs 0 times.
- If the condition never becomes false, you get an **infinite loop**.
- An **off-by-one error** happens when a loop runs one time too many or too few.

**Digit pattern (memorize):** `n % 10` gets the last digit, `n / 10` removes it.



▶ **Step through:** [the digit-sum `while` loop](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Demo%20%7B%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20int%20n%20%3D%20472%3B%0A%20%20%20%20%20%20%20%20int%20sum%20%3D%200%3B%0A%20%20%20%20%20%20%20%20while%20%28n%20%3E%200%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20sum%20%2B%3D%20n%20%25%2010%3B%0A%20%20%20%20%20%20%20%20%20%20%20%20n%20%2F%3D%2010%3B%0A%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%20%20%20%20System.out.println%28sum%29%3B%0A%20%20%20%20%7D%0A%7D&mode=display&py=java) — watch every variable change, one line at a time.

**Exercise:** [2.07 Digit Sum](../exercises/unit-2-selection-and-iteration/2.07-while-loops)

---

## 2.8 for Loops

```java
for (int i = 0; i < 5; i++) {   // initialize; condition; update
    System.out.print(i + " ");  // 0 1 2 3 4
}
```

Any `for` loop can be rewritten as a `while` loop:

```java
int i = 0;
while (i < 5) {
    System.out.print(i + " ");
    i++;
}
```

**Counting iterations:**

| Loop header | Runs |
|---|---|
| `for (int i = 0; i < n; i++)` | `n` times |
| `for (int i = 1; i <= n; i++)` | `n` times |
| `for (int i = a; i <= b; i++)` | `b - a + 1` times |
| `for (int i = 0; i < n; i += 2)` | about `n / 2` times |

**Exam traps:** the loop variable declared in the `for` header does not exist after the loop.

---

## 2.9 Implementing Selection and Iteration Algorithms

These patterns appear again and again on FRQ 1. Learn them by heart.

```java
// Sum / accumulator
int sum = 0;
for (int i = 1; i <= n; i++) { sum += i; }

// Count values that match a condition
int count = 0;
for (int i = 1; i <= n; i++) {
    if (i % 3 == 0) { count++; }
}

// Minimum / maximum: start with the first value, NOT with 0
int max = first;
// ... if (value > max) { max = value; }

// Check if ANY value matches: return true early
for (...) { if (condition) { return true; } }
return false;

// Check if ALL values match: return false early
for (...) { if (!condition) { return false; } }
return true;

// Divisibility / primes
boolean isPrime = n >= 2;
for (int d = 2; d * d <= n; d++) {
    if (n % d == 0) { isPrime = false; }
}
```

**Exam traps:** starting a max at `0` fails when all values are negative. Putting `return false;` inside the loop's `else` stops the loop after the first value.

**Exercise:** [2.08 For Loops](../exercises/unit-2-selection-and-iteration/2.08-for-loops)

---

## 2.10 Implementing String Algorithms

Loop through a String one character at a time with `substring(i, i + 1)`:

```java
// Count a letter
int count = 0;
for (int i = 0; i < s.length(); i++) {
    if (s.substring(i, i + 1).equals("a")) { count++; }
}

// Reverse
String rev = "";
for (int i = s.length() - 1; i >= 0; i--) {
    rev += s.substring(i, i + 1);
}

// Find every occurrence of a word (stop so that i + len <= length)
for (int i = 0; i + word.length() <= s.length(); i++) {
    if (s.substring(i, i + word.length()).equals(word)) { ... }
}
```

**Exam traps:** using `i <= s.length()` with `substring(i, i + 1)` throws an exception on the last step.

**Exercise:** [2.10 String Algorithms](../exercises/unit-2-selection-and-iteration/2.10-string-algorithms)

---

## 2.11 Nested Iteration

A loop inside another loop. The inner loop runs **completely** for each single iteration of the outer loop.

```java
for (int row = 1; row <= 3; row++) {
    for (int col = 1; col <= row; col++) {
        System.out.print("*");
    }
    System.out.println();
}
// *
// **
// ***
```



▶ **Step through:** [a nested loop that prints a triangle](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Demo%20%7B%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20for%20%28int%20row%20%3D%201%3B%20row%20%3C%3D%203%3B%20row%2B%2B%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20for%20%28int%20col%20%3D%201%3B%20col%20%3C%3D%20row%3B%20col%2B%2B%29%20%7B%0A%20%20%20%20%20%20%20%20%20%20%20%20%20%20%20%20System.out.print%28%22*%22%29%3B%0A%20%20%20%20%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%20%20%20%20%20%20%20%20System.out.println%28%29%3B%0A%20%20%20%20%20%20%20%20%7D%0A%20%20%20%20%7D%0A%7D&mode=display&py=java) — watch every variable change, one line at a time.

---

## 2.12 Informal Run-Time Analysis

Count how many times a statement runs:

```java
for (int i = 0; i < n; i++)          // outer: n times
    for (int j = 0; j < n; j++)      // inner: n times each
        count++;                     // runs n * n times
```

```java
for (int i = 0; i < n; i++)
    for (int j = i; j < n; j++)      // n, n-1, ..., 1
        count++;                     // runs n(n+1)/2 times
```

A **statement execution count** is how many times a line runs. Doubling `n` doubles a single loop's work but quadruples a nested loop's work.

**Exam traps:** trace small values by hand (n = 3 or 4) and count; don't guess.

**Exercise:** [2.11 Nested Loops](../exercises/unit-2-selection-and-iteration/2.11-nested-loops) covers 2.11–2.12.

---

## Unit 2 checklist

- [ ] I can rewrite a negated condition with De Morgan's laws.
- [ ] I can explain short-circuit evaluation and use it to avoid errors.
- [ ] I can count exactly how many times any loop runs.
- [ ] I can write sum, count, min/max, any/all, and digit algorithms from memory.
- [ ] I can traverse a String without going out of bounds.
- [ ] I finished all 6 Unit 2 exercises, the [Unit 2 MCQ set](../mcq/unit-2.md) and the [FRQ 1 practice](../frq).
