# Coffee Shop Testing Project

This project demonstrates how to set up unit testing for a Java coffee shop application using JUnit 5 and JaCoCo.

## Project Structure

```text
src/
  main/
    java/com/coffeeshop/
      CoffeeShop.java
      ChatService.java
      OrderQueue.java
      Order.java
      OrderStatus.java
      DatabaseUtil.java
  test/
    java/com/coffeeshop/
      OrderQueueTest.java
      ChatTest.java
      DatabaseUtilTest.java
      CoffeeShopTest.java
```

## Run Tests

```bash
mvn test
```

## Generate and View Coverage (JaCoCo)

Run:

```bash
mvn clean test
```

Then open:

`target/site/jacoco/index.html` (under your project root)

JaCoCo is configured as version `0.8.14` in `pom.xml`, which supports newer JDK runtimes used by Maven while your application sources target Java 17.

## IDE Coverage Instructions

### IntelliJ IDEA
1. Right-click `src/test/java` or a test class.
2. Choose **Run Tests with Coverage**.
3. Open the Coverage tool window to inspect class-by-class metrics.

### Eclipse
1. Right-click the project.
2. Choose **Coverage As → JUnit Test** (with EclEmma installed).
3. Review line and branch coverage in the Coverage view.

### VS Code
1. Install the Java Extension Pack and a coverage extension (for example, JaCoCo report viewer).
2. Run tests from the Testing panel.
3. Open JaCoCo HTML report at `target/site/jacoco/index.html`.

## Test Best Practices Used

- **Isolation:** tests are independent and reset state with `@BeforeEach` / `@AfterEach`.
- **Readability:** test names describe behavior and expected outcome.
- **Meaningful coverage:** tests validate happy paths and edge cases.
- **Maintainability:** constants are used for repeated values.

## References

- [JUnit User Guide](https://junit.org/junit5/docs/current/user-guide/)
- [JaCoCo Documentation](https://www.jacoco.org/jacoco/trunk/doc/)
