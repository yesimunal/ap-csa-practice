# 4.06 – Reading Text Files

**Unit 4 – Data Collections** · Topics 4.6

**Concepts:** `File`, `Scanner(File)`, `hasNext`, `nextInt`, `nextLine`, `throws IOException`

📖 **Study first:** [4.6 Using Text Files](../../../lessons/unit-4.md#46-using-text-files)

## Your task

Write static methods in `FileStats.java`. Each takes a file name and reads the file with `new Scanner(new File(fileName))`.

- `countLines(String fileName)` – number of lines
- `sumNumbers(String fileName)` – the file contains only integers separated by spaces/newlines; return their sum
- `longestWord(String fileName)` – the longest word (use `next()`); first one wins on a tie

Each method header must include `throws IOException`. Sample files are in the `data/` folder.

## Check your work

```bash
javac *.java
java FileStatsTest
```

Every line prints `PASS` when your code is correct. If a line says `FAIL`, it shows what was expected and what your code returned.

**Watch your code run step by step:** in Codespaces, open `FileStatsTest.java`, click in the margin next to a line in your method to set a breakpoint (red dot), then click **Debug** above `main`. Use **Step Over** / **Step Into** and watch the variables change. See [Step through your code](../../../README.md#step-through-your-code).

Stuck? Re-read the lesson, trace your code by hand with the failing input, and only then look at the reference solution in [`solutions/`](../../../solutions/unit-4-data-collections/4.06-text-files).
