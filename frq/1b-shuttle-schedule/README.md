# FRQ 1 practice – Shuttle Schedule

**Question type:** Methods and Control Structures · **Suggested time:** 22 minutes

## How to practice

1. Set a timer for 22 minutes (the real exam gives 90 minutes for 4 FRQs).
2. Write your answer in `ShuttleSchedule.java` **without compiling or running it**. On the real exam you type your code in the Bluebook app and cannot run it.
3. When time is up, grade yourself with the scoring guideline in [`solutions/frq/1b-shuttle-schedule/SCORING.md`](../../solutions/frq/1b-shuttle-schedule/SCORING.md).
4. Only then compile and run the tests: `javac *.java` then `java ShuttleScheduleTest`.

---

A school shuttle app shows students how long until the next departure. Times are Strings in 24-hour `"HH:MM"` format, always 5 characters, for example `"07:45"` or `"18:05"`.

**(a)** Write `toMinutes`, which returns the number of minutes after midnight.

| Call | Returns |
|---|---|
| `toMinutes("00:00")` | `0` |
| `toMinutes("07:45")` | `465` |
| `toMinutes("23:59")` | `1439` |

You may use `Integer.parseInt(String s)`, which converts a String of digits to an `int` (e.g. `Integer.parseInt("07")` returns `7`).

```java
public static int toMinutes(String time)
```

**(b)** Write `minutesUntil`, which returns how many minutes a student who checks the app at time `now` must wait for a shuttle leaving at time `departure`. If `departure` is earlier than `now`, the shuttle leaves **the next day**. If they are equal, return `0`. You **must** use `toMinutes` appropriately.

| Call | Returns |
|---|---|
| `minutesUntil("07:30", "07:45")` | `15` |
| `minutesUntil("07:45", "07:45")` | `0` |
| `minutesUntil("23:50", "00:10")` | `20` |

```java
public static int minutesUntil(String now, String departure)
```
