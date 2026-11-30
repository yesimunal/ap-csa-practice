# FRQ 3 practice – Weather Log

**Question type:** Data Analysis with ArrayList · **Suggested time:** 22 minutes

## How to practice

1. Set a timer for 22 minutes (the real exam gives 90 minutes for 4 FRQs).
2. Write your answer in `WeatherLog.java` **without compiling or running it**. On the real exam you type your code in the Bluebook app and cannot run it.
3. When time is up, grade yourself with the scoring guideline in [`solutions/frq/3b-weather-log/SCORING.md`](../../solutions/frq/3b-weather-log/SCORING.md).
4. Only then compile and run the tests: `javac *.java` then `java WeatherLogTest`.

---

The `Reading` class is given (see `Reading.java`). Do not change it.

```java
public class Reading {
    public Reading(int day, double temp)
    public int getDay()
    public double getTemp()
}
```

A `WeatherLog` stores readings in day order in an `ArrayList<Reading>`. Write the `WeatherLog` method `longestWarmStreak`. It returns the length of the **longest run of consecutive readings** whose temperature is **greater than** `threshold`. If no reading is above the threshold (or the list is empty), it returns `0`.

Example temperatures: `{18.0, 25.5, 26.0, 19.0, 27.0, 28.5, 30.0, 22.0}`

| Call | Returns | Why |
|---|---|---|
| `longestWarmStreak(24.0)` | `3` | 27.0, 28.5, 30.0 |
| `longestWarmStreak(20.0)` | `4` | 27.0, 28.5, 30.0, 22.0 |
| `longestWarmStreak(35.0)` | `0` | |

```java
public int longestWarmStreak(double threshold)
```
