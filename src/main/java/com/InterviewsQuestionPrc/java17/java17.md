# Java 17 Features - Questions with Code Examples

This document lists important Java 17 features in question-and-answer format, along with code examples.

---

### 1. What are Sealed Classes in Java 17?

**Answer:** Sealed classes restrict which other classes may extend or implement them. This allows for more controlled and predictable class hierarchies.

```java
// Shape.java
public sealed class Shape permits Circle, Rectangle {}

final class Circle extends Shape {}
non-sealed class Rectangle extends Shape {}
```

---

### 2. What is the new `switch` enhancement (preview)?

**Answer:** Java 17 includes pattern matching for `switch` as a preview feature.

```java
public class PatternSwitch {
    public static String typeOfObject(Object obj) {
        return switch (obj) {
            case Integer i -> "Integer: " + i;
            case String s -> "String: " + s;
            default -> "Unknown type";
        };
    }
}
```

---

### 3. What is the context of `Record` classes in Java 17?

**Answer:** Records are a special kind of class for data carriers. They are final and immutable by default.

```java
public record Person(String name, int age) {}

// Usage
Person p = new Person("Alice", 30);
System.out.println(p.name());
```

---

### 4. What is a Text Block?

**Answer:** Text blocks allow multi-line strings using `"""` syntax.

```java
String json = """
    {
        "name": "John",
        "age": 25
    }
    """;
```

---

### 5. What is the use of `instanceof` pattern matching?

**Answer:** It allows you to both check and cast in a single line.

```java
Object obj = "Hello";
if (obj instanceof String s) {
    System.out.println(s.toUpperCase());
}
```

---

### 6. What is a Hidden Class?

**Answer:** Hidden classes are intended for use by frameworks that generate classes at runtime and do not need to be accessible by name.

```java
// Advanced use case with MethodHandles (not shown here)
```

---

### 7. How does Java 17 improve `NullPointerException` messages?

**Answer:** It provides better information in stack traces when a `NullPointerException` occurs.

```java
String str = null;
System.out.println(str.length()); // Shows which variable was null
```

---

### 8. What is Strong Encapsulation of JDK Internals?

**Answer:** By default, Java 17 strongly encapsulates internal APIs, even for reflective access.

---

### 9. What are Platform-Specific Deserialization Filters?

**Answer:** They improve security by allowing configuration of deserialization filters at the JVM level.

```bash
# Example: Use this in startup flags
-Djdk.serialFilter=...
```

---

### 10. How do you use enhanced pseudo-random number generators?

**Answer:** Java 17 introduces a new `RandomGenerator` interface with multiple implementations.

```java
import java.util.random.RandomGenerator;

RandomGenerator rand = RandomGenerator.of("L64X128MixRandom");
System.out.println(rand.nextInt(100));
```

---

