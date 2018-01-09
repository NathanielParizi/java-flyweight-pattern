# Flyweight in Java

**Pattern type:** Structural (GoF).

A glyph factory shares immutable glyph descriptions. A placement stores the position separately for each occurrence.

## Design tradeoff

Sharing saves repeated glyph descriptions. The factory retains cached glyphs throughout its lifetime.

## Big O complexity

Expected O(1) lookup per character. For n placements and u unique glyphs, storage is O(n + u).

## Run the example and tests

```sh
javac FlyweightExample.java PatternTest.java
java FlyweightExample
java -ea PatternTest
```

Example output

```text
true
```
