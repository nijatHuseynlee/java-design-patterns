# Java Design Patterns — Practice Tasks

A collection of hands-on design pattern exercises implemented in Java. Each task presents a real-world problem, and the goal is to identify the appropriate pattern and implement a clean solution.

## Tech Stack

- Java 21
- Maven

## Project Structure

```
src/main/java/com/nijat/designpatternstasks/
├── creational/
├── structural/
├── behavioral/
└── combined/
```

Each folder contains a `PROBLEM.md` describing the scenario, requirements, and expected output.

---

## Creational Patterns

| Pattern | Scenario |
|---|---|
| [**Builder**](src/main/java/com/nijat/designpatternstasks/creational/builder) | Document Generator System |
| [**Factory Method**](src/main/java/com/nijat/designpatternstasks/creational/factoryMethod2) | Payment Processing System |
| [**Factory Method**](src/main/java/com/nijat/designpatternstasks/creational/factoryMethod) | Cloud Storage Export System |
| [**Prototype**](src/main/java/com/nijat/designpatternstasks/creational/prototype) | Game Monster Spawning System |
| [**Abstract Factory**](src/main/java/com/nijat/designpatternstasks/creational/abstractFactory) | Cross-Platform UI Theme System |
| [**Singleton**](src/main/java/com/nijat/designpatternstasks/creational/singleton) | Application Configuration Manager |

---

## Structural Patterns

| Pattern | Scenario |
|---|---|
| [**Adapter**](src/main/java/com/nijat/designpatternstasks/structural/adapter) | Third-Party Payment Gateway Integration |
| [**Decorator**](src/main/java/com/nijat/designpatternstasks/structural/decorator) | Coffee Shop Ordering System |
| [**Composite**](src/main/java/com/nijat/designpatternstasks/structural/composite) | File System Implementation |
| [**Facade**](src/main/java/com/nijat/designpatternstasks/structural/facade) | Home Theater System |
| [**Proxy**](src/main/java/com/nijat/designpatternstasks/structural/proxy2) | Image Gallery System |
| [**Proxy**](src/main/java/com/nijat/designpatternstasks/structural/proxy) | Translation API Quota Proxy |
| [**Bridge**](src/main/java/com/nijat/designpatternstasks/structural/bridge) | Text Editor Character Rendering |
| [**Bridge**](src/main/java/com/nijat/designpatternstasks/structural/bridge2) | Cross-Platform Notification System |
| [**Flyweight**](src/main/java/com/nijat/designpatternstasks/structural/flyweight) | Multiplayer Game Particle System |

---

## Behavioral Patterns

| Pattern | Scenario |
|---|---|
| [**Strategy**](src/main/java/com/nijat/designpatternstasks/behavioral/strategy) | E-Commerce Discount System |
| [**Observer**](src/main/java/com/nijat/designpatternstasks/behavioral/observer) | Stock Price Alert System |
| [**Chain of Responsibility**](src/main/java/com/nijat/designpatternstasks/behavioral/chanOfResponsibility) | Expense Approval System |
| [**Iterator**](src/main/java/com/nijat/designpatternstasks/behavioral/iterator) | Playlist Navigator |
| [**Memento**](src/main/java/com/nijat/designpatternstasks/behavioral/memento) | Text Editor Undo/Redo System |
| [**State**](src/main/java/com/nijat/designpatternstasks/behavioral/state) | Online Order Lifecycle |
| [**Visitor**](src/main/java/com/nijat/designpatternstasks/behavioral/visitor) | E-Commerce Product Tax & Discount Report |
| [**Command**](src/main/java/com/nijat/designpatternstasks/behavioral/command) | Bank Transaction Manager |
| [**Command**](src/main/java/com/nijat/designpatternstasks/behavioral/command2) | Restaurant Order System |
| [**Mediator**](src/main/java/com/nijat/designpatternstasks/behavioral/mediator) | Airport Traffic Control System |
| [**Mediator**](src/main/java/com/nijat/designpatternstasks/behavioral/mediator2) | Team Collaboration Chat System |
| [**Template Method**](src/main/java/com/nijat/designpatternstasks/behavioral/template) | Data Export Pipeline |

---

## Combined Patterns

| Patterns | Scenario |
|---|---|
| [Builder, Chain of Responsibility, Decorator, Observer, Strategy](src/main/java/com/nijat/designpatternstasks/combined/task17) | E-Commerce Order Processing System |
| [Adapter, Composite, Facade, Factory, Iterator, Singleton](src/main/java/com/nijat/designpatternstasks/combined/task18) | Smart Home Automation System |
| [Multiple](src/main/java/com/nijat/designpatternstasks/combined/task19) | Document Editor System |

---

## How to Run

```bash
# Clone the repository
git clone <repo-url>
cd java-design-patterns-tasks

# Build
mvn compile

# Run any MainApp (example)
mvn exec:java -Dexec.mainClass="com.nijat.designpatternstasks.behavioral.state.MainApp"
```

## How to Use

1. Open a `PROBLEM.md` in any task folder
2. Read the problem statement and requirements
3. Try to identify the pattern
4. Implement the solution
5. Compare your output with the expected output in the problem file
