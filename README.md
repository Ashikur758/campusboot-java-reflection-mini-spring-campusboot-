# CampusBoot – Custom Annotations & Java Reflection

A mini Java framework inspired by Spring Boot, built using **Java Custom Annotations and Reflection API** without any external libraries.

CampusBoot demonstrates how frameworks like Spring Boot use annotations and runtime reflection to manage objects, inject configuration values, validate data, and map URL paths to methods.

## 🎯 Project Objectives

- Understand Java Custom Annotations.
- Learn Runtime Annotation Processing using Reflection.
- Build a simple Inversion of Control (IoC) container.
- Inject configuration values into private fields.
- Validate object fields using custom annotations.
- Implement a basic URL routing mechanism.

## 🛠️ Technologies Used

- Java 11+
- Java Reflection API
- Custom Annotations
- Java Collections Framework

## 📂 Project Structure

```text
CampusBoot/
│
├── Component.java
├── Value.java
├── Range.java
├── Route.java
│
├── Container.java
├── Validator.java
├── Router.java
│
├── GradeController.java
├── ReportPrinter.java
├── Student.java
│
├── Main.java
├── answers.txt
└── README.md
```

## 🏷️ Custom Annotations

| Annotation | Purpose |
|---|---|
| `@Component` | Marks a class as a managed component. |
| `@Value` | Injects configuration values into fields. |
| `@Range` | Validates integer fields within a specified range. |
| `@Route` | Maps URL paths to methods. |

All annotations use `@Retention(RetentionPolicy.RUNTIME)` so they can be accessed through Java Reflection at runtime.

## ⚙️ Core Features

### 1. IoC Container
The `Container` class:
- Scans classes for `@Component`.
- Creates objects using no-argument constructors.
- Registers beans in a Map.
- Skips classes without `@Component`.

### 2. Configuration Value Injection
The framework uses `@Value` to inject configuration values into private fields.

Supported data types:
- String
- int

### 3. Field Validation
The `Validator` class checks fields annotated with `@Range` and generates validation violation messages.

### 4. URL Routing
The `Router` class searches registered beans for methods annotated with `@Route` and invokes the matching method.

If no route is found, it returns:

```text
404 Not Found: /unknown
```

## 🚀 How to Run

### Step 1: Clone the Repository

```bash
git clone https://github.com/Ashikur758/CampusBoot.git
```

### Step 2: Open the Project

Open the project folder in IntelliJ IDEA or another Java IDE.

### Step 3: Compile

```bash
javac *.java
```

### Step 4: Run

```bash
java Main
```

## 📌 Expected Output

```text
[Container] Registered: gradeController (GradeController)
[Container] Skipped: ReportPrinter (no @Component)
[Container] Injected: app.name -> GradeController.appName
[Container] Injected: app.passMark -> GradeController.passMark

--- Validation ---
VIOLATION: score - Score must be between 0 and 100 (actual: 120)
OK
VIOLATION: semester - Value out of range (actual: 15)

--- Routing ---
[Router] /hello -> Welcome to CampusBoot
[Router] /status -> Pass mark is 40
[Router] /unknown -> 404 Not Found: /unknown
```

## 📚 Learning Outcomes

Through this project, I learned:

- How custom annotations work in Java.
- How Reflection accesses classes, fields, and methods.
- How an IoC container manages objects.
- How configuration injection works.
- How annotation-based validation works.
- How annotation-based routing works.
- The basic concepts behind Spring Boot's annotation-driven architecture.


## 📄 License

This project was developed for academic and educational purposes.
