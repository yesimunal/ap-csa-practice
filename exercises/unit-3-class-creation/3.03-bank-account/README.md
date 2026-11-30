# 3.03 – Bank Account

**Unit 3 – Class Creation** · Topics 3.1–3.5

**Concepts:** instance variables, constructors, accessors, mutators, encapsulation

📖 **Study first:** [3.1 Abstraction and Program Design](../../../lessons/unit-3.md#31-abstraction-and-program-design), [3.2 Impact of Program Design](../../../lessons/unit-3.md#32-impact-of-program-design), [3.3 Anatomy of a Class](../../../lessons/unit-3.md#33-anatomy-of-a-class), [3.4 Constructors](../../../lessons/unit-3.md#34-constructors), [3.5 Methods: How to Write Them](../../../lessons/unit-3.md#35-methods-how-to-write-them)

## Your task

Complete the `BankAccount` class:

- `private` instance variables for the owner's name and the balance
- constructor `BankAccount(String owner, double initialBalance)`
- `getOwner()` and `getBalance()`
- `deposit(double amount)` – adds `amount` only if it is positive
- `withdraw(double amount)` – subtracts and returns `true` only if `amount` is positive **and** not more than the balance; otherwise changes nothing and returns `false`

**Design question (3.1–3.2):** why are the instance variables `private`? What could go wrong if they were `public`?

## Check your work

```bash
javac *.java
java BankAccountTest
```

Every line prints `PASS` when your code is correct. If a line says `FAIL`, it shows what was expected and what your code returned.

**Watch your code run step by step:** in Codespaces, open `BankAccountTest.java`, click in the margin next to a line in your method to set a breakpoint (red dot), then click **Debug** above `main`. Use **Step Over** / **Step Into** and watch the variables change. See [Step through your code](../../../README.md#step-through-your-code).

Stuck? Re-read the lesson, trace your code by hand with the failing input, and only then look at the reference solution in [`solutions/`](../../../solutions/unit-3-class-creation/3.03-bank-account).
