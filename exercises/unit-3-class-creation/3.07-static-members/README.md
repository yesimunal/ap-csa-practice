# 3.07 – Student IDs

**Unit 3 – Class Creation** · CED topics 3.7–3.8
**Concepts:** `static` variables and methods, scope, `public` vs `private`

Complete the `Student` class:

- a `private static int` that counts how many Student objects have been created
- each student gets a unique id: the first student is `1001`, the next `1002`, ...
- `getName()`, `getId()`
- `static int getCount()` – how many students exist
- `static void resetCount()` – sets the count back to 0 (so ids start at 1001 again)

**Scope question:** which variables are local, which are instance, which are class (static) variables?

> 🇹🇷 static değişkenlerle tüm nesneler arasında paylaşılan bir sayaç tut.

## Run the tests

```bash
javac *.java
java StudentTest
```

Every line says `PASS` when your code is correct.
