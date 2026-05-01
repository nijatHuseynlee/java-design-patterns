# Task 25: Airport Traffic Control System

## Problem Statement

You are building an **airport traffic control system**. Multiple aircraft need to land and take off, but they cannot communicate directly with each other — if they did, every plane would need to know about every other plane, creating a tangled web of dependencies. Instead, all communication must go through a central **control tower**.

## The Problem

```java
public class Aircraft {
    private List<Aircraft> otherAircraft; // knows about every other plane

    public void requestLanding() {
        for (Aircraft other : otherAircraft) {
            if (other.isOnRunway()) {
                System.out.println("Runway busy, waiting...");
                return;
            }
        }
        this.land();
    }
}
// Adding a new aircraft type (helicopter, drone) = update every other class
// 10 aircraft = 90 direct references between them
```

**Problems:**
- Aircraft are tightly coupled to each other — each knows about all others
- Coordination logic is scattered across every aircraft class
- Adding a new aircraft type requires updating all existing aircraft
- No single point to enforce runway rules or log traffic

## Requirements

### 1. `AirTrafficMediator` interface:

```java
public interface AirTrafficMediator {
    void requestLanding(Aircraft aircraft);
    void requestTakeoff(Aircraft aircraft);
    void notify(Aircraft aircraft, String event);
}
```

### 2. `Aircraft` (abstract colleague):

```java
public abstract class Aircraft {
    protected AirTrafficMediator mediator;
    protected String callSign;

    public Aircraft(AirTrafficMediator mediator, String callSign) { ... }

    public abstract void land();
    public abstract void takeoff();

    // Sends request through the mediator — never directly to other aircraft
    public void requestLanding()  { mediator.requestLanding(this); }
    public void requestTakeoff()  { mediator.requestTakeoff(this); }
    public String getCallSign()   { return callSign; }
}
```

### 3. Concrete aircraft:

| Class | `land()` behaviour | `takeoff()` behaviour |
|---|---|---|
| `CommercialFlight` | prints boarding announcement | prints departure announcement |
| `PrivateJet` | prints arrival notice | prints departure notice |
| `CargoPlane` | prints unloading notice | prints freight notice |

### 4. `ControlTower` (Concrete Mediator):

Enforces the following rules:

| Rule | Detail |
|---|---|
| **One runway** | Only one aircraft may use the runway at a time |
| **Queue** | If runway is busy, the requesting aircraft joins a waiting queue |
| **Auto-clear** | When an aircraft finishes landing or takeoff, the tower clears the runway and signals the next aircraft in the queue |
| **Log all events** | Every request and clearance is logged with `[TOWER]` prefix |

```java
public class ControlTower implements AirTrafficMediator {
    public void requestLanding(Aircraft aircraft) { ... }
    public void requestTakeoff(Aircraft aircraft) { ... }
    public void notify(Aircraft aircraft, String event) { ... }
    public void runwayCleared(Aircraft aircraft) { ... } // called after landing/takeoff completes
}
```

### 5. `notify()` usage:

Aircraft call `mediator.notify(this, "landed")` or `mediator.notify(this, "departed")` at the end of `land()` / `takeoff()` to signal the tower that the runway is free.

## Expected Output

```
=== Airport Traffic Control System ===

[TOWER] Runway is clear.

[TOWER] TK-101 requesting landing.
[TOWER] Runway cleared for TK-101. Proceed to land.
[Commercial] TK-101: Passengers please prepare for arrival.
[TOWER] TK-101 has landed. Runway is now free.

[TOWER] G-JETS requesting landing.
[TOWER] Runway cleared for G-JETS. Proceed to land.
[PrivateJet] G-JETS: Private aircraft arriving.
[TOWER] G-JETS has landed. Runway is now free.

[TOWER] TK-101 requesting takeoff.
[TOWER] Runway cleared for TK-101. Proceed to take off.
[Commercial] TK-101: Flight TK-101 departing. Bon voyage!
[TOWER] TK-101 has departed. Runway is now free.

--- Busy runway scenario ---

[TOWER] CARGO-1 requesting landing.
[TOWER] Runway cleared for CARGO-1. Proceed to land.
[TOWER] TK-202 requesting landing.
[TOWER] Runway is busy. TK-202 added to queue. Position: 1
[TOWER] G-JETS requesting takeoff.
[TOWER] Runway is busy. G-JETS added to queue. Position: 2
[Cargo]  CARGO-1: Cargo plane unloading freight.
[TOWER] CARGO-1 has landed. Runway is now free.
[TOWER] Runway cleared for TK-202 (from queue). Proceed to land.
[Commercial] TK-202: Passengers please prepare for arrival.
[TOWER] TK-202 has landed. Runway is now free.
[TOWER] Runway cleared for G-JETS (from queue). Proceed to take off.
[PrivateJet] G-JETS: Private aircraft departing.
[TOWER] G-JETS has departed. Runway is now free.
```

## Success Criteria

- Aircraft classes contain **no references to other aircraft** — all coordination goes through the mediator
- Adding a new aircraft type (e.g. `Helicopter`) requires only a new subclass — `ControlTower` needs no changes
- The runway queue is managed entirely inside `ControlTower` — aircraft are unaware of it
- `notify()` is the mechanism aircraft use to signal completion — tower reacts by clearing and processing the queue
- `MainApp` demonstrates both normal flow and the busy-runway queue scenario

Identify the pattern and implement it!
