# 3.03 – Bank Account

**Unit 3 – Class Creation** · CED topics 3.1–3.5
**Concepts:** instance variables, constructors, accessors, mutators, encapsulation

Complete the `BankAccount` class:

- `private` instance variables for the owner's name and the balance
- constructor `BankAccount(String owner, double initialBalance)`
- `getOwner()` and `getBalance()`
- `deposit(double amount)` – adds `amount` only if it is positive
- `withdraw(double amount)` – subtracts and returns `true` only if `amount` is positive **and** not more than the balance; otherwise changes nothing and returns `false`

**Design question (3.1–3.2):** why are the instance variables `private`? What could go wrong if they were `public`?

> 🇹🇷 Kapsülleme kullanarak bir banka hesabı sınıfı tasarla.

## Run the tests

```bash
javac *.java
java BankAccountTest
```

Every line says `PASS` when your code is correct.
