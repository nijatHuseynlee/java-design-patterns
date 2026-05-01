# Task 13: Multiplayer Game Particle System

## Problem Statement

You are building a **multiplayer shooter game** that spawns thousands of particles every second — bullet trails, explosions, smoke clouds. Each particle is created as a full object storing its type, color, texture, size, and position. Under heavy combat, the game spawns 50,000+ particles per second.

## The Problem

```java
class Particle {
    String type;     // "bullet", "smoke", "explosion"
    String color;    // "red", "gray", "orange"
    String texture;  // large texture data loaded per object
    int size;        // fixed per type
    int x, y;        // position on screen
    int velocityX, velocityY;
}

// During one explosion:
for (int i = 0; i < 5000; i++) {
    particles.add(new Particle("explosion", "orange", loadTexture("explosion.png"), 8, x++, y++, vx, vy));
}
// 5000 objects, each holding a full copy of the same texture and type metadata
```

All 5,000 explosion particles share identical `type`, `color`, `texture`, and `size`. Only `x`, `y`, `velocityX`, and `velocityY` differ per particle. The game is crashing with `OutOfMemoryError` during large battles.

## Requirements

1. **Particle properties:**
   - Shared across same-type particles: `type`, `color`, `texture`, `size`
   - Unique per particle: `x`, `y`, `velocityX`, `velocityY`

2. **Particle types to support:**
   - `bullet` — white, small
   - `smoke` — gray, medium
   - `explosion` — orange, large

3. **Your task:**
   - Separate shared state from unique state
   - Reuse particle type objects — never create duplicate instances for the same type
   - Pass unique state at render/move time, not stored inside the shared object
   - A factory that returns existing instances for known types

## Expected Output

```
=== Battle Simulation ===
[ParticleFactory] Creating new particle type: bullet
[ParticleFactory] Creating new particle type: smoke
[ParticleFactory] Reusing existing particle type: bullet
[ParticleFactory] Creating new particle type: explosion
[ParticleFactory] Reusing existing particle type: explosion
[ParticleFactory] Reusing existing particle type: smoke

Rendering bullet at (10, 20) velocity (-3, 1) | texture=bullet.png color=white size=2
Rendering smoke at (50, 80) velocity (0, -1) | texture=smoke.png color=gray size=6
Rendering bullet at (15, 25) velocity (-3, 1) | texture=bullet.png color=white size=2
Rendering explosion at (100, 100) velocity (2, -2) | texture=explosion.png color=orange size=12
Rendering explosion at (105, 98) velocity (-1, 3) | texture=explosion.png color=orange size=12
Rendering smoke at (60, 90) velocity (0, -1) | texture=smoke.png color=gray size=6

=== Memory Report ===
Total particles rendered: 6
Unique particle type objects: 3
Objects saved: 3
```

## Success Criteria

- Shared state (type, color, texture, size) lives in a single reusable object per particle type
- Unique state (x, y, velocityX, velocityY) is passed as parameters, not stored in the shared object
- Factory never creates two instances of the same particle type
- `render(x, y, velocityX, velocityY)` accepts extrinsic state as arguments
- Memory report shows object reuse

Identify the pattern and implement it!
