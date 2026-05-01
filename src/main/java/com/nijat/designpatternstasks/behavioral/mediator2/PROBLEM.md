# Task 26: Team Collaboration Chat System

## Problem Statement

You are building a **team collaboration tool** where employees can send messages to each other and to channels. Without a mediator, every user holds direct references to every other user they want to communicate with. As the team grows, the number of direct connections explodes and adding a new user means updating everyone else.

## The Problem

```java
public class Employee {
    private List<Employee> colleagues;  // knows every other person directly

    public void sendMessage(String message, Employee recipient) {
        recipient.receive(message, this);  // tight coupling
    }

    public void broadcast(String message) {
        for (Employee colleague : colleagues) {
            colleague.receive(message, this);  // must maintain this list manually
        }
    }
    // Adding a new employee = update every existing employee's colleague list
}
```

**Problems:**
- Every employee is directly coupled to every other employee
- Broadcasting requires each user to maintain and iterate their own colleague list
- No central place to apply rules (mute, log, role-based filtering)
- Joining or leaving the team requires changes in all other employees' code

## Requirements

### 1. `ChatMediator` interface:

```java
public interface ChatMediator {
    void sendMessage(String message, Employee sender, Employee recipient); // direct message
    void broadcastMessage(String message, Employee sender);               // send to all except sender
    void broadcastToRole(String message, Employee sender, String role);   // send to matching role only
    void addEmployee(Employee employee);
    void removeEmployee(Employee employee);
}
```

### 2. `Employee` (abstract colleague):

```java
public abstract class Employee {
    protected ChatMediator mediator;
    protected String name;
    protected String role;    // "MANAGER", "DEVELOPER", "DESIGNER"

    public Employee(ChatMediator mediator, String name, String role) { ... }

    public abstract void receive(String message, String senderName);

    public void sendTo(Employee recipient, String message)         { mediator.sendMessage(message, this, recipient); }
    public void broadcast(String message)                          { mediator.broadcastMessage(message, this); }
    public void broadcastToRole(String message, String role)       { mediator.broadcastToRole(message, this, role); }
    public String getName()                                        { return name; }
    public String getRole()                                        { return role; }
}
```

### 3. Concrete employees:

| Class | `receive()` behaviour |
|---|---|
| `Manager` | prints with `[MANAGER]` prefix, also logs urgent messages |
| `Developer` | prints with `[DEV]` prefix |
| `Designer` | prints with `[DESIGN]` prefix |

### 4. `TeamChatRoom` (Concrete Mediator):

Enforces the following rules:

| Rule | Detail |
|---|---|
| **Direct message** | Delivers message only to the specified recipient |
| **Broadcast** | Delivers to all registered employees except the sender |
| **Role filter** | `broadcastToRole(message, sender, role)` delivers only to employees with a matching role |
| **Message log** | Every message is logged with timestamp-style counter `[MSG #n]` |
| **Join / Leave** | `addEmployee()` and `removeEmployee()` print a notice and update the member list |

```java
public class TeamChatRoom implements ChatMediator {
    public void sendMessage(String message, Employee sender, Employee recipient) { ... }
    public void broadcastMessage(String message, Employee sender) { ... }
    public void broadcastToRole(String message, Employee sender, String role) { ... }
    public void addEmployee(Employee employee) { ... }
    public void removeEmployee(Employee employee) { ... }
}
```

## Expected Output

```
=== Team Chat Room ===

[ROOM] Alice (MANAGER) joined the chat.
[ROOM] Bob (DEVELOPER) joined the chat.
[ROOM] Carol (DEVELOPER) joined the chat.
[ROOM] Dave (DESIGNER) joined the chat.

--- Direct Messages ---
[MSG #1] Alice → Bob    : Can you review the PR?
[DEV] Bob received: "Can you review the PR?"
[MSG #2] Bob → Alice    : Sure, will do!
[MANAGER] Alice received: "Sure, will do!"

--- Broadcast ---
[MSG #3] Alice → ALL    : Team standup in 5 minutes!
[DEV]    Bob   received: "Team standup in 5 minutes!"
[DEV]    Carol received: "Team standup in 5 minutes!"
[DESIGN] Dave  received: "Team standup in 5 minutes!"

--- Role Broadcast ---
[MSG #4] Alice → DEVELOPER : Please push your changes before EOD.
[DEV] Bob   received: "Please push your changes before EOD."
[DEV] Carol received: "Please push your changes before EOD."

--- Leave and Rejoin ---
[ROOM] Bob (DEVELOPER) left the chat.
[MSG #5] Alice → ALL    : Updated the roadmap doc.
[DEV]    Carol received: "Updated the roadmap doc."
[DESIGN] Dave  received: "Updated the roadmap doc."

[ROOM] Bob (DEVELOPER) joined the chat.
[MSG #6] Bob → ALL      : Back online!
[MANAGER] Alice received: "Back online!"
[DEV]     Carol received: "Back online!"
[DESIGN]  Dave  received: "Back online!"
```

## Success Criteria

- `Employee` subclasses hold **no references to other employees** — all messaging goes through the mediator
- `TeamChatRoom` is the only place that knows who is in the room
- `removeEmployee()` immediately stops that employee from receiving messages
- `broadcastToRole()` delivers only to matching roles without any `if/else` inside `Employee` classes
- Adding a new employee type requires only a new subclass — `TeamChatRoom` needs no changes
- `MainApp` demonstrates: direct message, broadcast, role broadcast, leave, and rejoin

Identify the pattern and implement it!
