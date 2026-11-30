# AP CSA Practice

A free, complete, open-source course for **AP Computer Science A**. It follows the College Board course framework that took effect in fall 2025 (Units 1–4, Topics 1.1–4.17) and prepares you for both sections of the exam.

| What's inside | How much |
|---|---|
| 📖 [Lessons](lessons) – every exam topic explained with examples and exam traps | 4 units, 53 topics |
| 💻 [Coding exercises](exercises) with automatic tests | 26 exercises |
| 📝 [Multiple-choice practice](mcq) with explained answers | 42 questions |
| ✍️ [Free-response practice](frq) in the 4 official question types, with scoring guidelines | 8 FRQs |
| 🗓️ [Study plan](STUDY-PLAN.md) – full-year and 6-week review schedules, exam strategy | |
| 🧾 [Java cheat sheet](lessons/quick-reference.md) | |

Plain Java, no libraries, no build tools. Works on any computer with Java 17+, or entirely in the browser with GitHub Codespaces.

---

## How to use this repository

### For each topic, follow the same 4 steps

```
 1. LEARN          2. PRACTICE          3. CHECK              4. TEST YOURSELF
 lessons/      →   exercises/       →   run the tests     →   mcq/ and frq/
 read + run        fill in the          javac *.java          answer on paper,
 the examples      // TODO parts        java XxxTest          then open answers
```

1. **Learn:** read the topic in `lessons/unit-N.md`. Type the examples and run them.
2. **Practice:** open the matching exercise folder and fill in every `// TODO`.
3. **Check:** run the tests from inside the exercise folder. Fix your code until every line says `PASS`.
4. **Test yourself:** at the end of each unit, do the unit's MCQ set and the FRQs listed in the unit checklist.

Use the [study plan](STUDY-PLAN.md) to know what to do each week.

### Getting started (one-time setup)

**Option A – in the browser (nothing to install)**

1. On this page, click the green **Code** button → **Codespaces** → **Create codespace on main**.
2. A VS Code editor opens in your browser with Java ready.
3. In the terminal at the bottom, go to an exercise and run the tests:

```bash
cd exercises/unit-1-using-objects-and-methods/1.02-expressions
javac *.java
java TimeCalcTest
```

**Option B – on your own computer**

1. Install a JDK (version 17 or newer), e.g. from [adoptium.net](https://adoptium.net).
2. Click **Code → Download ZIP** and unzip it, or `git clone` this repository.
3. Open a terminal in an exercise folder and run `javac *.java` then `java <ClassName>Test`.

> **Tip:** Work on your own copy. Click **Fork** (top right) to get your own version of this repository where you can save your answers.

### Reading the test output

```
PASS  hours(3725)
FAIL  minutes(3725)   expected: 2   got: 0
PASS  seconds(3725)

1 test(s) failed.
```

Each `FAIL` line shows the input, what was expected and what your code returned. Trace your code by hand with that input to find the bug.

### Step through your code

Seeing code run one line at a time is the fastest way to understand it, and it's exactly the skill the multiple-choice section tests (tracing). There are two ways:

**1. Java visualizer (no setup, best for short examples)**
Lessons and MCQ answers have **▶ Step through** links. Click one and the code opens in the [Java visualizer](https://pythontutor.com/java.html). Press **Next** to run one line at a time and watch the variables, objects, arrays and method calls appear as boxes and arrows. You can also paste any of your own code there.

**2. Debugger in Codespaces (for your exercise code)**
The repository is set up so a Codespace opens with Java and the debugger ready.

1. Open the exercise's test file, e.g. `TimeCalcTest.java`.
2. Click just left of a line number in **your** method to set a **breakpoint** (a red dot appears).
3. Click **Debug** above the line `public static void main`.
4. The program stops at your breakpoint. Use the toolbar at the top:
   - **Step Over** (F10): run this line, go to the next one
   - **Step Into** (F11): go inside the method being called
   - **Continue** (F5): run to the next breakpoint
5. The **Variables** panel on the left shows the current value of every variable.

If the editor shows "duplicate class" errors (the same class name exists in `exercises/` and `solutions/`), open just the exercise folder: **File → Open Folder…**, choose the exercise folder, and try again.

Tip: before stepping, predict what each variable will be. Then check. That's how you practice for the exam.

---

## Course map

### Unit 1 – Using Objects and Methods

Lesson: [lessons/unit-1.md](lessons/unit-1.md) · MCQ: [mcq/unit-1.md](mcq/unit-1.md)

| Topics | Exercise | Concepts |
|---|---|---|
| 1.1–1.3 | [Time Calculator](exercises/unit-1-using-objects-and-methods/1.02-expressions) | variables, int/double, `/` and `%`, String concatenation |
| 1.4–1.6 | [Input and Casting](exercises/unit-1-using-objects-and-methods/1.04-input-and-casting) | `Scanner` input, casting, compound assignment (`+=`, `++`) |
| 1.7–1.10 | [Temperature](exercises/unit-1-using-objects-and-methods/1.09-temperature) | method signatures, parameters, return values, calling class methods |
| 1.11 | [Math Class](exercises/unit-1-using-objects-and-methods/1.11-math-class) | `Math.sqrt`, `Math.pow`, `Math.abs`, `Math.random` |
| 1.12–1.14 | [Using Objects](exercises/unit-1-using-objects-and-methods/1.12-objects) | creating objects with `new`, calling instance methods, `null` |
| 1.15 | [String Methods](exercises/unit-1-using-objects-and-methods/1.15-strings) | `length`, `substring`, `indexOf`, `equals`, `compareTo`, `toUpperCase` |

### Unit 2 – Selection and Iteration

Lesson: [lessons/unit-2.md](lessons/unit-2.md) · MCQ: [mcq/unit-2.md](mcq/unit-2.md)

| Topics | Exercise | Concepts |
|---|---|---|
| 2.1–2.4 | [Grades and Leap Years](exercises/unit-2-selection-and-iteration/2.03-if-statements) | boolean expressions, `if`/`else if`/`else`, nested ifs |
| 2.5–2.6 | [Compound Booleans](exercises/unit-2-selection-and-iteration/2.05-compound-booleans) | `&&`, `\|\|`, `!`, short-circuit evaluation, De Morgan's laws |
| 2.7 | [Digit Sum](exercises/unit-2-selection-and-iteration/2.07-while-loops) | `while` loops, `% 10` and `/ 10` |
| 2.8–2.9 | [For Loops](exercises/unit-2-selection-and-iteration/2.08-for-loops) | `for` loops, accumulators, counting, early return |
| 2.10 | [String Algorithms](exercises/unit-2-selection-and-iteration/2.10-string-algorithms) | traversing a String with a loop, `substring`, building a new String |
| 2.11–2.12 | [Nested Loops](exercises/unit-2-selection-and-iteration/2.11-nested-loops) | nested iteration, building patterns, counting loop executions (run-time analysis) |

### Unit 3 – Class Creation

Lesson: [lessons/unit-3.md](lessons/unit-3.md) · MCQ: [mcq/unit-3.md](mcq/unit-3.md)

| Topics | Exercise | Concepts |
|---|---|---|
| 3.1–3.5 | [Bank Account](exercises/unit-3-class-creation/3.03-bank-account) | instance variables, constructors, accessors, mutators, encapsulation |
| 3.6 | [Fraction](exercises/unit-3-class-creation/3.06-fraction) | passing and returning object references, creating new objects in methods, `toString` |
| 3.7–3.8 | [Student IDs](exercises/unit-3-class-creation/3.07-static-members) | `static` variables and methods, scope, `public` vs `private` |
| 3.9 | [Point and this](exercises/unit-3-class-creation/3.09-this-keyword) | `this` to refer to instance variables and the current object, passing `this` |

### Unit 4 – Data Collections

Lesson: [lessons/unit-4.md](lessons/unit-4.md) · MCQ: [mcq/unit-4.md](mcq/unit-4.md)

| Topics | Exercise | Concepts |
|---|---|---|
| 4.1–4.4 | [Array Basics](exercises/unit-4-data-collections/4.03-array-basics) | creating arrays, indexing, `length`, standard and enhanced `for` traversals |
| 4.5 | [Array Algorithms](exercises/unit-4-data-collections/4.05-array-algorithms) | standard algorithms: duplicates, sorted check, shift/rotate, pairs of elements |
| 4.6 | [Reading Text Files](exercises/unit-4-data-collections/4.06-text-files) | `File`, `Scanner(File)`, `hasNext`, `nextInt`, `nextLine`, `throws IOException` |
| 4.7–4.9 | [Score Stats with ArrayList](exercises/unit-4-data-collections/4.08-arraylist-basics) | wrapper classes (`Integer`, `Double`), autoboxing, `ArrayList` methods and traversals |
| 4.10 | [ArrayList Algorithms](exercises/unit-4-data-collections/4.10-arraylist-algorithms) | removing while traversing, inserting at an index, building lists |
| 4.11–4.13 | [2D Arrays: Seating Chart](exercises/unit-4-data-collections/4.11-2d-arrays) | creating 2D arrays, row-major and column-major traversal, 2D algorithms |
| 4.14 | [Linear and Binary Search](exercises/unit-4-data-collections/4.14-searching) | linear search, binary search, counting comparisons |
| 4.15 | [Selection and Insertion Sort](exercises/unit-4-data-collections/4.15-sorting) | selection sort, insertion sort, swapping, tracing passes |
| 4.16 | [Recursion](exercises/unit-4-data-collections/4.16-recursion) | base case, recursive call, tracing the call stack |
| 4.17 | [Recursive Binary Search and Merge Sort](exercises/unit-4-data-collections/4.17-recursive-search-sort) | recursive binary search, merge sort, divide and conquer |

### Free-response practice

| FRQ type | Practice |
|---|---|
| 1 – Methods and Control Structures | [Word Game](frq/1a-word-game), [Shuttle Schedule](frq/1b-shuttle-schedule) |
| 2 – Class Design | [Gym Pass](frq/2a-gym-pass), [Library Book](frq/2b-library-book) |
| 3 – Data Analysis with ArrayList | [Playlist](frq/3a-playlist), [Weather Log](frq/3b-weather-log) |
| 4 – 2D Array | [Seating Chart](frq/4a-seating-chart), [Elevation Map](frq/4b-elevation-map) |

---

## For teachers

- Every lesson, exercise, MCQ set and FRQ is mapped to course framework topic numbers, so you can assign them week by week alongside AP Classroom.
- Reference solutions and FRQ scoring guidelines are in [`solutions/`](solutions). If you give students a copy without solutions, delete that folder from your fork.
- The exercises are self-checking, so students get feedback immediately and you can spend class time on the students who are stuck.
- Every reference solution is tested automatically on each change (see the **Actions** tab and `run-tests.sh`).
- The MCQ answers that involve code tracing were verified by running the code.

## Contributing

New exercises, MCQs, FRQs and bug reports are welcome. See [CONTRIBUTING.md](CONTRIBUTING.md).

## License

[MIT](LICENSE). Free to use, copy and adapt in any classroom.

*AP is a registered trademark of the College Board, which is not affiliated with and does not endorse this project. Always check the official Course and Exam Description and use AP Classroom's official practice materials as well.*
