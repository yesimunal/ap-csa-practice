# Unit 3 – Class Creation

**Exam weight:** 10–18% of the multiple-choice section. **FRQ 2 (Class Design)** asks you to write a complete class.
**After this unit you can:** design and write your own classes with constructors, instance variables, and methods.

---

## 3.1 Abstraction and Program Design

**Abstraction** means hiding details so you can focus on what matters.

- **Data abstraction:** a class bundles related data. A `BankAccount` holds an owner and a balance; users don't care how they are stored.
- **Procedural abstraction:** a method gives a name to a block of code. You call `deposit(50)` without knowing how it works inside.

When designing a class, ask: *What does each object need to know?* (instance variables) and *What does it need to do?* (methods).

A simple design sketch:

```
BankAccount
-------------------------
- owner : String
- balance : double
-------------------------
+ BankAccount(owner, initialBalance)
+ getBalance() : double
+ deposit(amount) : void
+ withdraw(amount) : boolean
```

(`-` means private, `+` means public.)

---

## 3.2 Impact of Program Design

Programs affect real people. Good design considers:

- **Reliability:** testing with normal, boundary and invalid inputs.
- **Privacy and security:** protecting personal data the program stores.
- **Intellectual property:** respecting licenses when you reuse code. (This repository uses the MIT license, which allows reuse with credit.)
- **Accessibility and bias:** a program should work fairly for all users.

These ideas appear in multiple-choice questions as "which is a possible effect of this program?" items.

---

## 3.3 Anatomy of a Class

```java
public class BankAccount {
    // instance variables: always private
    private String owner;
    private double balance;

    // constructor: same name as the class, no return type
    public BankAccount(String owner, double initialBalance) {
        this.owner = owner;
        balance = initialBalance;
    }

    // accessor (getter)
    public double getBalance() {
        return balance;
    }

    // mutator (changes the object's state)
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }
}
```

**Encapsulation:** instance variables are `private`, so other classes can only change them through methods you control. Methods that other classes use are `public`.

**Exam traps:** in FRQs, instance variables must be `private`, or you lose a point.

---

## 3.4 Constructors

- A constructor has the **same name as the class** and **no return type** (not even `void`).
- Its job is to give every instance variable a starting value.
- A class can have several constructors with different parameter lists (overloading).
- If you write no constructor, Java provides a default one with no parameters. Then instance variables get default values: `0`, `0.0`, `false`, `null`.

```java
public Point() {          // no-argument constructor
    x = 0;
    y = 0;
}

public Point(int x, int y) {
    this.x = x;
    this.y = y;
}
```

**Exam traps:** `public void Point()` is *not* a constructor, it's a method. If a constructor parameter has the same name as an instance variable, `x = x;` does nothing; you need `this.x = x;`.

---

## 3.5 Methods: How to Write Them

- **Accessor (getter):** returns information, does not change the object.
- **Mutator (setter or modifier):** changes instance variables, often `void`.
- A `toString()` method returns a String describing the object; it is called automatically by `println(obj)` and `"" + obj`.

```java
public String toString() {
    return owner + ": $" + balance;
}
```

A method can have local variables. They exist only while the method runs.

**Exercise:** [3.03 Bank Account](../exercises/unit-3-class-creation/3.03-bank-account) covers 3.1–3.5.

---

## 3.6 Methods: Passing and Returning References of an Object

When you pass an object to a method, the method receives a **copy of the reference**, so both refer to the same object. The method **can change the object's state** (if it has mutators), but reassigning the parameter does not affect the caller.

```java
public static void addBonus(BankAccount acct) {
    acct.deposit(10);             // changes the caller's object
    acct = new BankAccount("X", 0); // caller is NOT affected
}
```

A method can **create and return a new object**:

```java
public Fraction multiply(Fraction other) {
    return new Fraction(numerator * other.numerator,
                        denominator * other.denominator);
}
```

Inside a class, a method may access the private variables of **another object of the same class** (`other.numerator` above).

**Exam traps:** returning a reference to a private mutable object (like an `ArrayList` instance variable) lets callers change it. Know the difference between modifying an object and reassigning a variable.



▶ **Step through:** [passing an object and a primitive to a method](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Demo%20%7B%0A%20%20%20%20public%20static%20void%20change%28Counter%20c%2C%20int%20n%29%20%7B%0A%20%20%20%20%20%20%20%20c.add%285%29%3B%0A%20%20%20%20%20%20%20%20n%20%3D%20n%20%2B%205%3B%0A%20%20%20%20%20%20%20%20c%20%3D%20new%20Counter%28%29%3B%0A%20%20%20%20%7D%0A%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20Counter%20k%20%3D%20new%20Counter%28%29%3B%0A%20%20%20%20%20%20%20%20int%20x%20%3D%200%3B%0A%20%20%20%20%20%20%20%20change%28k%2C%20x%29%3B%0A%20%20%20%20%20%20%20%20System.out.println%28k.getValue%28%29%20%2B%20%22%20%22%20%2B%20x%29%3B%0A%20%20%20%20%7D%0A%7D%0A%0Aclass%20Counter%20%7B%0A%20%20%20%20private%20int%20value%3B%0A%0A%20%20%20%20public%20void%20add%28int%20n%29%20%7B%0A%20%20%20%20%20%20%20%20value%20%2B%3D%20n%3B%0A%20%20%20%20%7D%0A%0A%20%20%20%20public%20int%20getValue%28%29%20%7B%0A%20%20%20%20%20%20%20%20return%20value%3B%0A%20%20%20%20%7D%0A%7D&mode=display&py=java) — watch every variable change, one line at a time.

**Exercise:** [3.06 Fraction](../exercises/unit-3-class-creation/3.06-fraction)

---

## 3.7 Class Variables and Methods

A **`static` variable** belongs to the class. There is one copy, shared by all objects.

```java
public class Student {
    private static int count = 0;   // shared by all students
    private int id;                 // each student has its own

    public Student() {
        count++;
        id = 1000 + count;
    }

    public static int getCount() {
        return count;
    }
}
```

A **static method** is called with the class name (`Student.getCount()`) and **cannot use instance variables or `this`**, because it doesn't belong to any one object.

**Exam traps:** a static method accessing an instance variable is a compile error.



▶ **Step through:** [a `static` counter shared by all objects](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Demo%20%7B%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20Student%20a%20%3D%20new%20Student%28%29%3B%0A%20%20%20%20%20%20%20%20Student%20b%20%3D%20new%20Student%28%29%3B%0A%20%20%20%20%20%20%20%20Student%20c%20%3D%20new%20Student%28%29%3B%0A%20%20%20%20%20%20%20%20System.out.println%28a.getId%28%29%20%2B%20%22%20%22%20%2B%20c.getId%28%29%20%2B%20%22%20%22%20%2B%20Student.getCount%28%29%29%3B%0A%20%20%20%20%7D%0A%7D%0A%0Aclass%20Student%20%7B%0A%20%20%20%20private%20static%20int%20count%20%3D%200%3B%0A%20%20%20%20private%20int%20id%3B%0A%0A%20%20%20%20public%20Student%28%29%20%7B%0A%20%20%20%20%20%20%20%20count%2B%2B%3B%0A%20%20%20%20%20%20%20%20id%20%3D%201000%20%2B%20count%3B%0A%20%20%20%20%7D%0A%0A%20%20%20%20public%20int%20getId%28%29%20%7B%0A%20%20%20%20%20%20%20%20return%20id%3B%0A%20%20%20%20%7D%0A%0A%20%20%20%20public%20static%20int%20getCount%28%29%20%7B%0A%20%20%20%20%20%20%20%20return%20count%3B%0A%20%20%20%20%7D%0A%7D&mode=display&py=java) — watch every variable change, one line at a time.

---

## 3.8 Scope and Access

**Scope** is where a variable can be used:

| Variable | Declared | Usable |
|---|---|---|
| instance variable | in the class, outside methods | in all methods of the class |
| parameter | in the method header | inside that method |
| local variable | inside a method or block | from its declaration to the end of the `{ }` block |

If a local variable or parameter has the same name as an instance variable, the local one **shadows** the instance variable inside that method.

Access modifiers: `private` = only inside this class; `public` = anywhere.

**Exercise:** [3.07 Student IDs](../exercises/unit-3-class-creation/3.07-static-members) covers 3.7–3.8.

---

## 3.9 this Keyword

`this` refers to **the current object** (the one the method was called on).

Uses:

1. Tell an instance variable apart from a parameter with the same name: `this.x = x;`
2. Pass the current object to another method: `other.compareWith(this);`
3. Call another method of the same object: `this.distanceTo(p)` (the `this.` is optional here).

`this` cannot be used inside a `static` method.



▶ **Step through:** [the `size = size;` bug and the `this.size = size;` fix](https://pythontutor.com/visualize.html?via=ai#code=public%20class%20Demo%20%7B%0A%20%20%20%20public%20static%20void%20main%28String%5B%5D%20args%29%20%7B%0A%20%20%20%20%20%20%20%20Box%20broken%20%3D%20new%20Box%285%29%3B%0A%20%20%20%20%20%20%20%20FixedBox%20fixed%20%3D%20new%20FixedBox%285%29%3B%0A%20%20%20%20%20%20%20%20System.out.println%28broken.getSize%28%29%20%2B%20%22%20%22%20%2B%20fixed.getSize%28%29%29%3B%0A%20%20%20%20%7D%0A%7D%0A%0Aclass%20Box%20%7B%0A%20%20%20%20private%20int%20size%3B%0A%0A%20%20%20%20public%20Box%28int%20size%29%20%7B%0A%20%20%20%20%20%20%20%20size%20%3D%20size%3B%0A%20%20%20%20%7D%0A%0A%20%20%20%20public%20int%20getSize%28%29%20%7B%0A%20%20%20%20%20%20%20%20return%20size%3B%0A%20%20%20%20%7D%0A%7D%0A%0Aclass%20FixedBox%20%7B%0A%20%20%20%20private%20int%20size%3B%0A%0A%20%20%20%20public%20FixedBox%28int%20size%29%20%7B%0A%20%20%20%20%20%20%20%20this.size%20%3D%20size%3B%0A%20%20%20%20%7D%0A%0A%20%20%20%20public%20int%20getSize%28%29%20%7B%0A%20%20%20%20%20%20%20%20return%20size%3B%0A%20%20%20%20%7D%0A%7D&mode=display&py=java) — watch every variable change, one line at a time.

**Exercise:** [3.09 Point and this](../exercises/unit-3-class-creation/3.09-this-keyword)

---

## FRQ 2 – Class Design: how to earn every point

FRQ 2 gives a description and examples of a class, and you write the **whole class**. Graders look for:

1. `public class Name` header.
2. **Private** instance variables of the right types.
3. A constructor with the right parameters that initializes **every** instance variable.
4. Each method with the exact header (name, parameters, return type) from the examples.
5. Methods that update the state correctly and return the right values.

Tips: read the example table line by line. Each row tells you what a method call returns and how the state changes. Write the instance variables first.

Practice: [FRQ 2 problems](../frq).

---

## Unit 3 checklist

- [ ] I can write a full class with private data, a constructor, accessors and mutators without help.
- [ ] I know when I need `this.`.
- [ ] I can explain what happens when an object is passed to a method.
- [ ] I can explain static vs. instance and why a static method cannot use instance variables.
- [ ] I finished all 4 Unit 3 exercises, the [Unit 3 MCQ set](../mcq/unit-3.md) and the [FRQ 2 practice](../frq).
