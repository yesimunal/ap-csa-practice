# FRQ 1 practice – Word Game

**Question type:** Methods and Control Structures · **Suggested time:** 22 minutes

## How to practice

1. Set a timer for 22 minutes (the real exam gives 90 minutes for 4 FRQs).
2. Write your answer in `WordGame.java` **without compiling or running it**. On the real exam you type your code in the Bluebook app and cannot run it.
3. When time is up, grade yourself with the scoring guideline in [`solutions/frq/1a-word-game/SCORING.md`](../../solutions/frq/1a-word-game/SCORING.md).
4. Only then compile and run the tests: `javac *.java` then `java WordGameTest`.

---

A word game gives points for each word a player makes. You will write two static methods of the `WordGame` class.

**(a)** Write `scoreWord`. The score of a word is calculated like this:

- each vowel (`a`, `e`, `i`, `o`, `u`) is worth **1** point
- each other letter is worth **2** points
- if the word has **7 or more** letters, add a bonus of **5** points

All words contain only lowercase letters.

| Call | Returns | Why |
|---|---|---|
| `scoreWord("cat")` | `5` | c=2, a=1, t=2 |
| `scoreWord("queue")` | `6` | q=2, u=1, e=1, u=1, e=1 |
| `scoreWord("rhythms")` | `19` | 7 consonants × 2 = 14, plus bonus 5 |

```java
/** Returns the score of word as described in part (a).
 *  Precondition: word contains only lowercase letters, length > 0 */
public static int scoreWord(String word)
```

**(b)** Write `countHighScoring`. A sentence is made of lowercase words separated by **single spaces**, with no space at the start or end. The method returns how many words in the sentence have a score **greater than or equal to** `min`. You **must** call `scoreWord` appropriately to receive full credit.

| Call | Returns |
|---|---|
| `countHighScoring("the cat sat", 5)` | `3` |
| `countHighScoring("a big elephant", 6)` | `1` |
| `countHighScoring("hello", 100)` | `0` |

```java
/** Precondition: sentence is as described in part (b) */
public static int countHighScoring(String sentence, int min)
```
