# 1.12 – Using Objects

**Unit 1 – Using Objects and Methods** · CED topics 1.12–1.14
**Concepts:** creating objects with `new`, calling instance methods, `null`

`Rectangle.java` is **already written** — read it, don't change it.
In `Shapes.java` write static methods that *use* Rectangle objects:

- `makeSquare(int side)` – creates and returns a new `Rectangle`
- `totalArea(Rectangle a, Rectangle b)` – sum of the areas (call `getArea()`)
- `isSquare(Rectangle r)` – `true` if width equals height
- `safeArea(Rectangle r)` – returns `0` if `r` is `null`, otherwise its area

> 🇹🇷 Hazır verilen Rectangle sınıfından nesne oluştur ve metotlarını çağır.

## Run the tests

```bash
javac *.java
java ShapesTest
```

Every line says `PASS` when your code is correct.
