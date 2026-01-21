# RestAssured API Automation Framework

A **Java-based RestAssured API automation framework** for validating REST APIs using **Cucumber BDD**, **JUnit**, and **Data-Driven testing**. Designed for easy scalability, maintainability, and reusability.

---

## Table of Contents
- [Features](#features)  
- [Tech Stack](#tech-stack)  
- [Project Structure](#project-structure)  
- [Setup & Installation](#setup--installation)  
- [Running Tests](#running-tests)  
- [Cucumber Tags & Scenarios](#cucumber-tags--scenarios)  
- [Reporting](#reporting)
---

## Features
- **BDD with Cucumber** – Readable feature files for API scenarios  
- **Data-Driven Testing** – Scenario Outline examples support multiple test cases  
- **Reusable API methods** – Centralized API request and response handling (`ReusableMethods.java`)  
- **Payload management** – Structured API payloads (`Payloads.java`)  
- **Flexible test execution** – Run all or specific tagged scenarios  
- **Hooks** – Pre/post scenario setup and teardown (`Hooks.java`)  
- **Test Context management** – Share data between steps (`TestContext.java`)  

---

## Tech Stack
- **Java 8+**  
- **RestAssured** – API automation  
- **JUnit** – Test runner  
- **Cucumber** – BDD framework  
- **Maven** – Dependency management and build  
- **Git** – Version control  

---

## 📁 Project Structure

```text
RestAssuredFramework/
│
├── src/main/java/
│ └── pojoClasses/ # POJO classes for request/response mapping
│
├── src/main/resources/ # Static resources if needed
│
├── src/test/java/
│ ├── Resources/
│ │ ├── Payloads.java # API payloads
│ │ ├── ReusableMethods.java # Reusable API methods
│ │ └── config.properties # Configuration properties
│ │
│ ├── stepdefinitions/
│ │ ├── Hooks.java # Cucumber hooks
│ │ └── StepDefinition.java # Step definitions
│ │
│ ├── TestRunner/
│ │ └── TestRunner.java # Cucumber test runner
│ │
│ └── utils/
│ └── TestContext.java # Test context management
│
├── src/test/resources/
│ └── features/
│ └── LocationAPIValidations.feature # Feature files
│
├── pom.xml # Maven dependencies
```

---
## Setup & Installation
1. Clone the repository:
   ```bash
   git clone https://github.com/Priya7990/RestAssuredFramework.git
2. Open in Eclipse/IntelliJ IDEA as a Maven project.
3. Ensure Java 8+ is configured in your IDE.
4. Build the project:
            mvn clean install
5. Update config.properties with environment-specific values if needed.

---

### **Running Tests**

```markdown
### Running Tests

- **Run all tests**:
  Right-click `TestRunner.java` → Run as → JUnit Test

- **Run tests with specific tags**:
  Modify `@CucumberOptions` in `TestRunner.java`:

  ```java
  @CucumberOptions(
      features = "src/test/resources/features",
      glue = "stepdefinitions",
      tags = "@AddLocation and not @Skip", // Run only scenarios with this tag
      plugin = {"pretty"},
      monochrome = true
  )
```

---
###  **Cucumber Tags & Scenarios**
```markdown
### Cucumber Tags & Scenarios

- `@AddLocation` – Scenarios for adding a location  
- `@DeleteLocation` – Scenarios for deleting a location  
- `@Skip` – Scenarios to skip temporarily  

**Combine tags**:
```java
tags = "@AddLocation and not @Skip"
```

---
### **Reporting**

- Console output is formatted using the `pretty` plugin.
- HTML and JSON reports can be generated using Cucumber reporting plugins.

- Configure reporting in `TestRunner.java`
- Reports will be generated in `target/` folder.
```java
plugin = {
    "pretty",
    "html:target/cucumber-html-report",
    "json:target/cucumber.json"
}

