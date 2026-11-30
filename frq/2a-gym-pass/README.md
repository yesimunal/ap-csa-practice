# FRQ 2 practice – Gym Pass

**Question type:** Class Design · **Suggested time:** 22 minutes

## How to practice

1. Set a timer for 22 minutes (the real exam gives 90 minutes for 4 FRQs).
2. Write your answer in `GymPass.java` **without compiling or running it**. On the real exam you type your code in the Bluebook app and cannot run it.
3. When time is up, grade yourself with the scoring guideline in [`solutions/frq/2a-gym-pass/SCORING.md`](../../solutions/frq/2a-gym-pass/SCORING.md).
4. Only then compile and run the tests: `javac *.java` then `java GymPassTest`.

---

A gym sells passes with a fixed number of visits. Write the complete `GymPass` class.

- The constructor takes the member's name and the number of visits on the pass.
- `checkIn()` uses one visit and returns `true`. If no visits remain, it changes nothing and returns `false`.
- `addVisits(int n)` adds `n` visits to the pass (`n > 0`).
- `getRemaining()` returns the number of visits left.
- `getTotalCheckIns()` returns how many **successful** check-ins this pass has had.
- `toString()` returns the name, a colon, a space, and the remaining visits, e.g. `"Ada: 2"`.

| Statement | Return value | Explanation |
|---|---|---|
| `GymPass p = new GymPass("Ada", 2);` | | 2 visits |
| `p.checkIn();` | `true` | 1 visit left |
| `p.checkIn();` | `true` | 0 visits left |
| `p.checkIn();` | `false` | none left, nothing changes |
| `p.getTotalCheckIns();` | `2` | only successful check-ins count |
| `p.addVisits(5);` | | 5 visits left |
| `p.getRemaining();` | `5` | |
| `p.toString();` | `"Ada: 5"` | |

Your class must use good encapsulation (private instance variables). The test file will not compile until your class has all the required methods.
