# 4.06 – Reading Text Files

**Unit 4 – Data Collections** · CED topics 4.6
**Concepts:** `File`, `Scanner(File)`, `hasNext`, `nextInt`, `nextLine`, `throws IOException`

Write static methods in `FileStats.java`. Each takes a file name and reads the file with `new Scanner(new File(fileName))`.

- `countLines(String fileName)` – number of lines
- `sumNumbers(String fileName)` – the file contains only integers separated by spaces/newlines; return their sum
- `longestWord(String fileName)` – the longest word (use `next()`); first one wins on a tie

Each method header must include `throws IOException`. Sample files are in the `data/` folder.

> 🇹🇷 File ve Scanner ile metin dosyasından veri oku.

## Run the tests

```bash
javac *.java
java FileStatsTest
```

Every line says `PASS` when your code is correct.
