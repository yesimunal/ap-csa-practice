# Study Plan and Exam Guide

## The exam at a glance

| | Section I: Multiple Choice | Section II: Free Response |
|---|---|---|
| Questions | 42 (4 answer choices each) | 4 |
| Time | 90 minutes (about 2 min per question) | 90 minutes (about 22 min per question) |
| Weight | 55% of your score | 45% of your score (25 points) |
| What you do | trace code, predict output, spot errors | write Java methods and a class |

The exam is fully digital in the **Bluebook** app. You type your FRQ answers but **cannot compile or run them**, so practice writing code without a compiler. You get the official **Java Quick Reference** during the whole exam.

**The four FRQs** are always the same types:

1. **Methods and Control Structures:** write methods with loops, `if`s and String/Math calls (Unit 1–2).
2. **Class Design:** write a complete class (Unit 3).
3. **Data Analysis with ArrayList:** write a method that analyzes or changes an `ArrayList` of objects (Unit 4).
4. **2D Array:** write a method that traverses or builds a 2D array (Unit 4).

**Unit weights in the multiple-choice section:**

| Unit | Weight |
|---|---|
| 1 – Using Objects and Methods | 15–25% |
| 2 – Selection and Iteration | 25–35% |
| 3 – Class Creation | 10–18% |
| 4 – Data Collections | 30–40% |

---

## Plan A: the full school year (about 30 weeks)

Each week: read the lesson topics → do the exercises → fix them until all tests pass. At the end of each unit, do the MCQ set and FRQs, and go back to any topic where you missed a question.

| Weeks | Topics | Exercises | Self-check |
|---|---|---|---|
| 1–2 | 1.1–1.6 | 1.02, 1.04 | |
| 3–4 | 1.7–1.11 | 1.09, 1.11 | |
| 5–6 | 1.12–1.15 | 1.12, 1.15 | [Unit 1 MCQ](mcq/unit-1.md) |
| 7–8 | 2.1–2.6 | 2.03, 2.05 | |
| 9–10 | 2.7–2.9 | 2.07, 2.08 | [FRQ 1a](frq/1a-word-game) |
| 11–12 | 2.10–2.12 | 2.10, 2.11 | [Unit 2 MCQ](mcq/unit-2.md), [FRQ 1b](frq/1b-shuttle-schedule) |
| 13–14 | 3.1–3.5 | 3.03 | |
| 15–16 | 3.6–3.9 | 3.06, 3.07, 3.09 | [Unit 3 MCQ](mcq/unit-3.md), [FRQ 2a](frq/2a-gym-pass), [FRQ 2b](frq/2b-library-book) |
| 17–18 | 4.1–4.5 | 4.03, 4.05 | |
| 19–20 | 4.6–4.10 | 4.06, 4.08, 4.10 | [FRQ 3a](frq/3a-playlist), [FRQ 3b](frq/3b-weather-log) |
| 21–22 | 4.11–4.13 | 4.11 | [FRQ 4a](frq/4a-seating-chart), [FRQ 4b](frq/4b-elevation-map) |
| 23–24 | 4.14–4.17 | 4.14, 4.15, 4.16, 4.17 | [Unit 4 MCQ](mcq/unit-4.md) |
| 25–30 | Review | redo any exercise you found hard | Plan B below |

## Plan B: 6-week exam review

Use this if you already took the course, or for the final weeks before the exam (usually in May).

| Week | Do |
|---|---|
| 1 | Re-read Unit 1 and Unit 2 lessons (only the **Exam traps** and checklists). Redo all Unit 1 and 2 MCQs. |
| 2 | Re-read Unit 3 and 4 lessons. Redo all Unit 3 and 4 MCQs. Make a list of every topic you missed. |
| 3 | FRQ week 1: do 1a, 2a, 3a, 4a timed (22 min each), grade with the scoring guidelines. |
| 4 | FRQ week 2: do 1b, 2b, 3b, 4b timed. Redo any FRQ where you lost more than 1 point. |
| 5 | Take a full official practice exam from AP Classroom (ask your teacher), timed: 90 + 90 minutes. |
| 6 | Review your mistakes from week 5. Re-read the [Java cheat sheet](lessons/quick-reference.md). Rest the day before the exam. |

---

## Exam strategy

### Multiple choice

- **Trace with a table.** Write each variable as a column and update it line by line. Don't trace in your head.
- **Plug in small values.** For "which expression is equivalent", try 2–3 concrete values in every option.
- **Watch for the classic traps:** integer division, `==` vs `.equals`, off-by-one loop bounds, `else if` vs separate `if`s, removing from an ArrayList in a forward loop, `length` vs `length()` vs `size()`.
- **There is no penalty for guessing.** Never leave a question blank. Skip hard ones and come back.

### Free response

- **Read the whole question first**, including every example. The examples are the specification.
- **Copy the method header exactly.**
- **Use the helper methods** the question gives you or the method you wrote in part (a). Part (b) gets full credit even if your part (a) was wrong, as long as you call it correctly.
- **Write something for every part.** Points are given for each correct piece (a correct loop, a correct condition, a correct return), not only for a perfect answer.
- **Don't add what isn't asked:** no printing, no checking preconditions, no extra instance variables.
- **Save 2 minutes per question** to re-read your code for `;`, `{}`, and `return`.

---

## How to know you're ready

You are ready for the exam when you can:

- [ ] pass every exercise without looking at the solutions,
- [ ] score 90% or higher on every MCQ set in this repository,
- [ ] earn at least 5 of 7 (or 4 of 5, 5 of 6) points on every FRQ here within 22 minutes,
- [ ] finish an official full practice exam in time.

This repository covers every topic in the course framework, but nothing can guarantee a score. Practicing with College Board's official released questions in **AP Classroom** as well is the best way to check that you're ready.
