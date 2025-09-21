_**1. You’re getting a `404 Not Found` error when hitting a valid REST endpoint. How do you debug it?**_

Here’s a step-by-step **debugging guide** for the Spring Boot error:

### ❌ `404 Not Found` for a valid REST endpoint

---

### ✅ **Typical Cause**

Spring Boot is unable to map your HTTP request to any controller handler method.

---

### 🔍 **Checklist to Debug**

#### ✅ 1. **Check URL Path**

* Ensure the URL you are hitting matches the path defined in your controller.

```java
@RestController
@RequestMapping("/api/users")
public class UserController {

    @GetMapping("/{id}")
    public String getUser(@PathVariable int id) {
        return "User: " + id;
    }
}
```

✅ Working URL: `http://localhost:8080/api/users/1`
❌ Wrong URL: `http://localhost:8080/users/1`

---

#### ✅ 2. **Check HTTP Method**

Make sure you're using the correct HTTP verb: `GET`, `POST`, etc.

✅ Using GET for:

```java
@GetMapping("/all")
```

❌ 404 if using POST on `/all`.

---

#### ✅ 3. **Check Base Path (`@RequestMapping`)**

* Make sure the class-level `@RequestMapping` is correctly defined.

```java
@RequestMapping("/api/users")
```

* If missing, your endpoint may shift to root (i.e., `/getUser` instead of `/api/users/getUser`).

---

#### ✅ 4. **Missing `@RestController` or `@Controller`**

Ensure your class is annotated:

```java
@RestController // Not just @Component
```

---

#### ✅ 5. **Package Scanning**

Ensure your controller class is in a package scanned by Spring Boot.

```java
@SpringBootApplication
public class MyApp {} // Should be in a parent package of all controllers
```

If controller is in `com.example.controller`, then `@SpringBootApplication` must be in `com.example` or above.

---

#### ✅ 6. **Check Port**

Make sure you're sending the request to the correct port (default: `8080`).

---

#### ✅ 7. **Check for Trailing Slashes**

Spring Boot is usually flexible with or without trailing slashes, but use consistent URL style:

* `/api/users/1` (preferred)
* `/api/users/1/` (can sometimes fail)

---

#### ✅ 8. **Spring Security Interference**

If using Spring Security, make sure the path is allowed in `WebSecurityConfigurerAdapter`:

```java
@Override
public void configure(HttpSecurity http) throws Exception {
    http.authorizeRequests()
        .antMatchers("/api/**").permitAll();
}
```

---

#### ✅ 9. **Check for `@PathVariable` and URL Matching**

Mismatch between mapping and actual URL:

```java
@GetMapping("/{id}")
public String getUser(@PathVariable("id") int id)
```

Wrong:

```java
@GetMapping("/id")
```

Or:

```java
@PathVariable("userId") int id  // doesn't match {id}
```

---

#### ✅ 10. **Check Console Logs**

At app startup, Spring Boot prints mapped endpoints. Look for:

```
Mapped "{[/api/users/{id}],methods=[GET]}"
```

If your endpoint isn’t listed → it’s not being registered.

---

### ✅ Final Working Example:

```java
@RestController
@RequestMapping("/api/users")
public class UserController {

    @GetMapping("/{id}")
    public ResponseEntity<String> getUser(@PathVariable int id) {
        return ResponseEntity.ok("User: " + id);
    }
}
```

🔗 URL: `http://localhost:8080/api/users/1`
📦 Package: `com.example.controller`
📍 App class in: `com.example`

---
**_2. You created a new entity and repository, but `Spring Boot throws NoSuchBeanDefinitionException`. What could be the cause?**_

### ❌ **Spring Boot Error**: `NoSuchBeanDefinitionException`

**Scenario**: You created a new Entity and Repository, but when running or autowiring the repository, you get:

```
org.springframework.beans.factory.NoSuchBeanDefinitionException:
No qualifying bean of type 'com.example.repository.MyEntityRepository' available
```

---

### ✅ **Possible Causes and Fixes**

#### 🔹 **1. Repository Class Not in Component Scan**

Spring Boot auto-scans packages **starting from the package of your main application class**.

📌 **Cause**: You placed the repository in a different package that isn't scanned.

✅ **Fix**:

* Ensure your repository is in the **same or sub-package** of your `@SpringBootApplication` class.

**Example:**

```java
// Application class in com.example
@SpringBootApplication
public class DemoApplication {}
```

Repository must be in:

```
com.example.repository.MyEntityRepository
```

❌ Wrong: `com.other.repository.MyEntityRepository` (unless explicitly scanned)

---

#### 🔹 **2. Missing `@Repository` Interface Extension**

You forgot to extend Spring Data interface.

📌 **Cause**: Repository class doesn't extend `JpaRepository`, `CrudRepository`, or similar.

✅ **Fix**:

```java
@Repository // Optional (Spring auto detects interfaces extending JpaRepository)
public interface MyEntityRepository extends JpaRepository<MyEntity, Long> {}
```

---

#### 🔹 **3. No `@Entity` Annotation or Missing Table Mapping**

The entity may not be recognized.

📌 **Cause**: Your entity class is missing `@Entity` or not in scanned packages.

✅ **Fix**:

```java
@Entity
@Table(name = "my_entity")
public class MyEntity {
    @Id
    private Long id;
}
```

Ensure the entity class is also in a scanned package.

---

#### 🔹 **4. Custom Configuration Without `@EnableJpaRepositories`**

If you're using **custom JPA configuration**, you must explicitly enable repository scanning.

✅ **Fix**:

```java
@Configuration
@EnableJpaRepositories(basePackages = "com.example.repository")
public class JpaConfig {}
```

---

#### 🔹 **5. Misspelled or Incorrect Bean Name Injection**

📌 **Cause**: You tried to `@Autowired` a bean using an incorrect name or field.

✅ **Fix**:

```java
@Autowired
private MyEntityRepository myEntityRepository;
```

Avoid:

```java
@Autowired
private MyRepositoryWrongName wrongName;
```

---

### ✅ Debugging Steps

1. ✅ Confirm `MyEntityRepository` is in the same base package (or configure `@EnableJpaRepositories`)
2. ✅ Check console for `MyEntityRepository` bean loading during startup.
3. ✅ Ensure correct spelling in `@Autowired`
4. ✅ Add logs or breakpoints if using custom configuration.
5. ✅ Run `mvn clean install` or `./gradlew clean build` to ensure build is updated.

---

### ✅ Working Example

```java
// Entity
@Entity
public class User {
    @Id
    private Long id;
    private String name;
}

// Repository
public interface UserRepository extends JpaRepository<User, Long> {}

// Controller or Service
@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User getUser(Long id) {
        return userRepository.findById(id).orElseThrow();
    }
}
```

---
**_**_3. Spring Boot application fails to start with `Port already in use`. How do you solve this?**_**_
When a **Spring Boot application fails to start with `Port already in use`**, it means **another process is already running on the port you're trying to use** (usually `8080`).

---

### 🔥 **Error Message Example**

```
Web server failed to start. Port 8080 was already in use.
```

---

### ✅ **Ways to Fix This Issue**

---

### 🔹 1. **Change the Port in `application.properties` or `application.yml`**

```properties
# application.properties
server.port=8081
```

```yaml
# application.yml
server:
  port: 8081
```

Use a different free port like `8081`, `9090`, `8888`, etc.

---

### 🔹 2. **Kill the Existing Process Using the Port**

#### On **Windows**:

Open Command Prompt (CMD):

```bash
netstat -ano | findstr :8080
```

This gives you the **PID** (Process ID). Then:

```bash
taskkill /PID <pid_number> /F
```

#### On **Linux/macOS**:

```bash
lsof -i :8080
```

Then kill it:

```bash
kill -9 <pid_number>
```

---

### 🔹 3. **Check for Other Spring Boot Apps Running**

You may have another instance of your Spring Boot app still running in:

* IntelliJ / Eclipse console
* Terminal session
* Background process

Stop it and rerun.

---

### 🔹 4. **Run Spring Boot App with a Dynamic Port Temporarily**

You can override the port while running the app:

```bash
./mvnw spring-boot:run -Dspring-boot.run.arguments="--server.port=8082"
```

Or:

```bash
java -jar myapp.jar --server.port=8083
```

---

### 🔹 5. **Use Embedded Server Configuration**

You can also programmatically set the port in your configuration class:

```java
@Bean
public ConfigurableServletWebServerFactory webServerFactory() {
    TomcatServletWebServerFactory factory = new TomcatServletWebServerFactory();
    factory.setPort(8084);
    return factory;
}
```

---

### ✅ Best Practices

* 🔁 Avoid hardcoding ports if deploying multiple microservices locally.
* ✅ Use profile-based ports:

```yaml
# application-dev.yml
server:
  port: 8081

# application-prod.yml
server:
  port: 8080
```

---

### ✅ Summary

| Step | Action                                     |
| ---- | ------------------------------------------ |
| 1️⃣  | Kill the process using the port            |
| 2️⃣  | Change the port in config                  |
| 3️⃣  | Run on a dynamic port temporarily          |
| 4️⃣  | Set port per Spring profile                |
| 5️⃣  | Add logic to select random port if testing |

---
**_4. You’re getting `Circular reference error` during bean creation. How do you resolve it?**_


If you're getting a **Circular reference error** during **Spring bean creation**, it means two or more beans are **mutually dependent**, forming a loop that Spring can’t resolve automatically. Here’s how to resolve it:

---

### ✅ **Step-by-step Solutions**

#### ✅ 1. **Use `@Lazy` Annotation**

* **Break the cycle** by making one bean lazy-initialized.

```java
@Component
public class A {
    private final B b;

    public A(@Lazy B b) {
        this.b = b;
    }
}
```

#### ✅ 2. **Refactor Dependencies**

* **Extract common logic** into a third bean (`C`) to eliminate direct dependency between `A` and `B`.

```java
@Component
public class C {
   // shared logic
}

@Component
public class A {
    private final C c;
    public A(C c) { this.c = c; }
}

@Component
public class B {
    private final C c;
    public B(C c) { this.c = c; }
}
```

#### ✅ 3. **Use `@PostConstruct` or Setter Injection**

* Use constructor injection for one bean and setter injection for the dependent one.

```java
@Component
public class A {
    private B b;

    @Autowired
    public void setB(B b) {
        this.b = b;
    }
}
```

#### ✅ 4. **Enable Circular References (Not recommended)**

* Spring Boot 2.6+ disables circular references by default.
* You can enable it (for legacy systems) by adding this in `application.properties`:

```properties
spring.main.allow-circular-references=true
```

> ⚠️ **Not recommended for new systems**, as circular dependencies are a design smell.

---

### 🚫 Example of a Circular Dependency

```java
@Component
public class A {
    @Autowired
    private B b;
}

@Component
public class B {
    @Autowired
    private A a;
}
```

---

### ✅ Best Practice

> **Avoid circular dependencies** by following SOLID principles and separating concerns clearly between beans.

---

### 🔄 What is **Circular Dependency**?

A **circular dependency** occurs when **two or more beans or classes depend on each other directly or indirectly**, forming a **loop**, which makes it impossible for the dependency injection framework (like Spring) to resolve the object graph.

---

### 🔁 **Simple Example**

```java
@Component
public class A {
    @Autowired
    private B b;
}

@Component
public class B {
    @Autowired
    private A a;
}
```

* `A` needs `B`
* `B` needs `A`
* 🔁 This creates a **cycle** ➝ Spring can't create either bean without the other ➝ ❌ `CircularReferenceException`

---

### 🔁 **Real-World Analogy**

* **Teacher** needs a **Student** object to assign marks.
* **Student** needs a **Teacher** object to get those marks.
* But who is created first?

---

### 🔎 **How Spring Handles It (Before Spring Boot 2.6)**

Spring allowed circular references via **setter injection** or **field injection** by creating a proxy, but:

* Constructor-based injection fails if a circular dependency exists.
* From **Spring Boot 2.6**, circular references are **disabled by default**.

---

### ⚠️ **Why is it a problem?**

* Makes your code **hard to understand**
* Difficult to test
* Introduces **tight coupling**
* Violates **SRP (Single Responsibility Principle)**

---

### ✅ **How to Avoid**

1. Use **constructor injection** (it fails fast).
2. Refactor: extract common logic to a third class.
3. Use `@Lazy` if you absolutely need it.

---
**_5. You added a custom validator but it’s not triggering. What could be the reason?_**

If your **custom validator is not triggering**, here are the **top 5 common reasons** with solutions:

---

### ✅ 1. **Missing `@Valid` or `@Validated` annotation**

🔴 **Problem**: You forgot to annotate the input in the controller.

```java
@PostMapping("/user")
public ResponseEntity<?> createUser(@RequestBody UserDTO userDto) { // ❌ no @Valid
```

✅ **Fix**:

```java
@PostMapping("/user")
public ResponseEntity<?> createUser(@Valid @RequestBody UserDTO userDto) {
```

---

### ✅ 2. **Custom annotation is missing `@Constraint` or `@Target`/`@Retention`**

🔴 **Problem**: You created the annotation but forgot required meta-annotations.

✅ **Fix**:

```java
@Documented
@Constraint(validatedBy = YourCustomValidator.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface YourCustomValidation {
    String message() default "Invalid data";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
```

---

### ✅ 3. **Validator class does not implement `ConstraintValidator` properly**

🔴 **Problem**: You didn’t implement the interface correctly or `initialize()`/`isValid()` is missing.

✅ **Fix**:

```java
public class YourCustomValidator implements ConstraintValidator<YourCustomValidation, String> {

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        return value != null && value.matches("some-regex");
    }
}
```

---

### ✅ 4. **Validation not applied on the right place**

🔴 **Problem**: You're validating a nested object but forgot to annotate the parent field with `@Valid`.

✅ **Fix**:

```java
class Wrapper {
    @Valid
    private Nested nested; // ✅ Needed to trigger validation on nested object
}
```

---

### ✅ 5. **Spring Boot's validation dependency is missing**

If your **custom validator is not triggering**, here are the **top 5 common reasons** with solutions:

---

### ✅ 1. **Missing `@Valid` or `@Validated` annotation**

🔴 **Problem**: You forgot to annotate the input in the controller.

```java
@PostMapping("/user")
public ResponseEntity<?> createUser(@RequestBody UserDTO userDto) { // ❌ no @Valid
```

✅ **Fix**:

```java
@PostMapping("/user")
public ResponseEntity<?> createUser(@Valid @RequestBody UserDTO userDto) {
```

---

### ✅ 2. **Custom annotation is missing `@Constraint` or `@Target`/`@Retention`**

🔴 **Problem**: You created the annotation but forgot required meta-annotations.

✅ **Fix**:

```java
@Documented
@Constraint(validatedBy = YourCustomValidator.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface YourCustomValidation {
    String message() default "Invalid data";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
```

---

### ✅ 3. **Validator class does not implement `ConstraintValidator` properly**

🔴 **Problem**: You didn’t implement the interface correctly or `initialize()`/`isValid()` is missing.

✅ **Fix**:

```java
public class YourCustomValidator implements ConstraintValidator<YourCustomValidation, String> {

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        return value != null && value.matches("some-regex");
    }
}
```

---

### ✅ 4. **Validation not applied on the right place**

🔴 **Problem**: You're validating a nested object but forgot to annotate the parent field with `@Valid`.

✅ **Fix**:

```java
class Wrapper {
    @Valid
    private Nested nested; // ✅ Needed to trigger validation on nested object
}
```

---

### ✅ 5. **Spring Boot's validation dependency is missing**

🔴 **Problem**: No validation JAR — Hibernate Validator (JSR-380) is not in your classpath.

✅ **Fix (Maven)**:

```xml
<dependency>
  <groupId>org.springframework.boot</groupId>
  <artifactId>spring-boot-starter-validation</artifactId>
</dependency>
```

---

### Bonus Tip 💡:

Use `BindingResult` or `MethodArgumentNotValidException` to check if validation is working and capture detailed errors.

---

**_6. You’re getting `Failed to convert value of type 'java.lang.String' to required type` in controller. What causes this?**_
The error **`Failed to convert value of type 'java.lang.String' to required type`** usually happens when **Spring cannot convert a request input into the expected method parameter type.**

---

### ✅ **Common Causes & Fixes**

#### 1. **Type mismatch in `@RequestParam`, `@PathVariable`, `@RequestBody`**

🔴 **Problem**: Your method expects a `Long`, `Integer`, or `Enum`, but input is a non-convertible `String`.

```java
@GetMapping("/user")
public ResponseEntity<?> getUser(@RequestParam Integer id) // expects a number
```

➡️ Call: `GET /user?id=abc` → ❌ Causes conversion error

✅ **Fix**: Send `id=123` (a valid number) or change type to `String` if needed.

---

#### 2. **Wrong format for dates or enums**

🔴 **Problem**: Spring can’t convert `"2024-11-01"` to `LocalDate` without proper format.

✅ **Fix**: Add formatting annotations:

```java
@GetMapping("/report")
public ResponseEntity<?> getReport(@RequestParam @DateTimeFormat(iso = ISO.DATE) LocalDate date) 
```

---

#### 3. **Missing or invalid Jackson configuration for `@RequestBody` objects**

🔴 **Problem**: You're sending a `String` in JSON for a field that expects `Integer`, etc.

✅ **Fix**: Ensure frontend/backend types match. Use proper JSON:

```json
{ "age": 25 } // ✅ Not { "age": "twenty-five" }
```

---

#### 4. **Custom converters not defined for custom types**

🔴 **Problem**: You pass a `String` that Spring doesn’t know how to convert to your custom class.

✅ **Fix**: Implement a `Converter<String, YourType>` and register it.

---

#### 5. **Empty strings being mapped to primitive types**

🔴 **Problem**: Spring tries to map `""` to `int`, `long`, etc., which is not allowed.

✅ **Fix**: Change type to wrapper (`Integer`, `Long`) or use a default value.

---

### 🔍 Example Error

```
Failed to convert value of type 'java.lang.String' to required type 'java.lang.Long'; 
nested exception is java.lang.NumberFormatException: For input string: "abc"
```

🛠️ **Fix**: Ensure the incoming request contains valid numbers.

---

### ✅ How to Debug

* Check the controller method signature.
* Verify incoming request parameters or JSON.
* Use logs or a debugger to inspect the incoming values.
* Use `@InitBinder` or `@ExceptionHandler` to catch conversion issues.

---





