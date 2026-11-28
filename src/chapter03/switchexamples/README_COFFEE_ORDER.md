# ☕ CoffeeOrder: Arrow Switch Statements in Java 21

A small, runnable example that shows how the **arrow form (`->`) of a switch statement** works, and why it needs **no `break`**.

Part of my OCP Java SE 21 (1Z0-830) study notes, **Chapter 3: Making Decisions**.

---

## What this example teaches

- How to write a **switch statement** with the **arrow form** (`->`)
- Why arrow branches **never fall through**, so no `break` is needed
- How to run **several lines** in one branch with a block `{ }`
- How to switch on an **enum**, including the Java 21 form `Size.LARGE`
- The difference between the **colon form** (`:`) and the **arrow form** (`->`)

---

## How to run

Requires **JDK 21** or later.

```bash
javac CoffeeOrder.java
java CoffeeOrder
```

Or in one step:

```bash
java CoffeeOrder.java
```

### Expected output

```
Small: 1 shot
Medium: 2 shots
Large: 3 shots
  (extra cup sleeve added)
```

---

## The code at a glance

```java
enum Size { SMALL, MEDIUM, LARGE }

static void prepare(Size size) {
    final int BASE_SHOTS = 1;

    switch (size) {
        case SMALL -> System.out.println("Small: " + BASE_SHOTS + " shot");
        case MEDIUM -> {
            int shots = BASE_SHOTS + 1;
            System.out.println("Medium: " + shots + " shots");
        }
        case Size.LARGE -> {
            int shots = BASE_SHOTS + 2;
            System.out.println("Large: " + shots + " shots");
            System.out.println("  (extra cup sleeve added)");
        }
    }
}
```

| Part | What it shows |
|---|---|
| `case SMALL -> …;` | A one-line branch: an expression after the arrow |
| `case MEDIUM -> { … }` | A block branch: several lines inside `{ }` |
| `int shots` in two blocks | Each block has its own scope, so the same name doesn't clash |
| `case Size.LARGE` | Java 21 allows the enum value with its type name. Plain `LARGE` works too |
| No `default` | A switch **statement** on an enum doesn't have to cover every value |

---

## Why is there no `break`?

Because this switch uses **arrows**, and **arrow branches never fall through**.
Java runs **exactly one** branch, then leaves the switch by itself. There's nothing for `break` to stop.

### Colon form: a staircase 🪜

Java jumps to the matching case and **keeps walking down** until it meets a `break`.

```java
switch (x) {
    case 1:
        System.out.println("one");   // no break...
    case 2:
        System.out.println("two");   // ...so this runs too
}
// x = 1 prints: one, two
```

### Arrow form: separate rooms 🚪

Java enters **only** the matching branch, runs it, and leaves.

```java
switch (x) {
    case 1 -> System.out.println("one");
    case 2 -> System.out.println("two");
    default -> System.out.println("other");
}
// x = 1 prints only: one
```

---

## Can I still write `break` with arrows?

| Code | Compiles? | Effect |
|---|---|---|
| `case SMALL -> { System.out.println("small"); break; }` | ✅ Yes | None. The switch would end there anyway |
| `case 1 -> break;` | ❌ No | Compile error |

The compile error:

```
unexpected statement in case, expected is an expression, a block or a throw statement
```

After `->`, Java accepts only **three** things:

1. **An expression**, such as `System.out.println("small");`
2. **A block** `{ … }`
3. **A `throw` statement**

---

## Summary: colon vs arrow

| | Colon `:` | Arrow `->` |
|---|---|---|
| Falls into the next case? | Yes, unless you write `break` | **Never** |
| Needs `break`? | Yes | **No** |
| Branches that run | From the match down to the first `break` | **Exactly one** |
| `break` allowed? | Yes, that's its job | Only inside `{ }`, and it changes nothing |
| Mix with the other form? | ❌ Not in the same switch | ❌ Not in the same switch |

> **Memory line:** `:` needs `break`, `->` never falls through.

---

## Try it yourself

Make one change at a time, predict the result, then run it.

| # | Change | What happens |
|---|---|---|
| 1 | Add `break;` at the end of the `MEDIUM` block | Compiles; output stays the same |
| 2 | Change `case SMALL -> System.out.println(…);` to `case SMALL -> break;` | ❌ Does not compile |
| 3 | Change one `->` into `:` | ❌ Does not compile: `:` and `->` can't be mixed in one switch |
| 4 | Change `case Size.LARGE` to `case LARGE` | Compiles; same output |
| 5 | Delete the whole `LARGE` branch | Compiles; `prepare(Size.LARGE)` prints nothing (statements don't have to cover every enum value) |

---

## Exam traps (OCP 1Z0-830)

- **Missing `break` in a colon switch** is the classic trap: always check whether several branches run.
- **Arrow branches never fall through**, so don't look for missing `break`s there.
- **`case X -> break;` does not compile**: only an expression, a block or a `throw` may follow `->`.
- **`:` and `->` can't be mixed** in the same switch.
- An arrow switch whose branches only call `void` methods (like `println`) is a **statement**, not a switch expression.
- **`case Size.LARGE`** is valid only from **Java 21**. Older mock tests may say otherwise.

---

## Related topics

- Switch **expressions** (`yield`, exhaustiveness, semicolons)
- Pattern matching with `switch` (`case Integer i when i > 10 ->`)
- Enums in depth: Chapter 7, *Beyond Classes*

---

*Study source: OCP Oracle Certified Professional Java SE 21 Developer Study Guide (Exam 1Z0-830) by Jeanne Boyarsky and Scott Selikoff.
The code in this example is my own and was compiled and run with Java 21.*