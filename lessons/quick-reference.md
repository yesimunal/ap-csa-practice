# Java Cheat Sheet for AP CSA

A one-page summary of the Java you need. During the exam you get the official **Java Quick Reference** (in the appendix of the College Board *Course and Exam Description*). Download it, read it before exam day, and know where everything is on it.

## Primitive types and operators

| | |
|---|---|
| Types | `int`, `double`, `boolean` |
| Arithmetic | `+ - * / %` (int / int → int) |
| Compound | `+= -= *= /= %= ++ --` |
| Relational | `== != < <= > >=` |
| Logical | `&& \|\| !` (short-circuit) |
| Casting | `(int) 3.9` → `3`, `(double) 7 / 2` → `3.5` |
| Limits | `Integer.MAX_VALUE`, `Integer.MIN_VALUE` |

## String

| Method | Returns |
|---|---|
| `length()` | number of characters |
| `substring(from, to)` | characters `from` … `to - 1` |
| `substring(from)` | `from` to the end |
| `indexOf(str)` | first index of `str`, or `-1` |
| `equals(other)` | `true` if same characters |
| `compareTo(other)` | `< 0`, `0`, `> 0` (alphabetical) |

## Math (all static)

| Method | Returns |
|---|---|
| `Math.abs(x)` | absolute value |
| `Math.pow(b, e)` | `double` |
| `Math.sqrt(x)` | `double` |
| `Math.random()` | `0.0 <= r < 1.0` |

Random int in `[min, max]`: `(int) (Math.random() * (max - min + 1)) + min`

## Wrapper classes

`Integer`, `Double` · autoboxing / unboxing · `Integer.parseInt(s)`, `Double.parseDouble(s)`

## Arrays

```java
int[] a = new int[5];        int[] b = {1, 2, 3};
a.length                     a[0] ... a[a.length - 1]
int[][] g = new int[rows][cols];
g.length (rows)              g[0].length (columns)        g[r][c]
```

## ArrayList<E>

| Method | Returns |
|---|---|
| `size()` | number of elements |
| `add(obj)` | `true`, appends |
| `add(index, obj)` | inserts, shifts right |
| `get(index)` | element |
| `set(index, obj)` | **old** element |
| `remove(index)` | **removed** element, shifts left |

## Files

```java
Scanner in = new Scanner(new File("data.txt"));   // method needs: throws IOException
in.hasNext()  in.hasNextInt()  in.hasNextLine()
in.next()     in.nextInt()     in.nextDouble()    in.nextLine()    in.close()
```

## Object

`equals(other)` · `toString()` (called automatically by `println` and string concatenation)

## Length — the classic mix-up

| Type | Syntax |
|---|---|
| array | `arr.length` |
| String | `s.length()` |
| ArrayList | `list.size()` |
