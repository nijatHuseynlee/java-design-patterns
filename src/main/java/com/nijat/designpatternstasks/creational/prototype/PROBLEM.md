# Task 3: Game Monster Spawning System

## Problem Statement

You are building a **Monster Spawning System** for a video game. Creating each monster from scratch is expensive (loading models, AI, animations), but you need to spawn hundreds of monsters during gameplay.

## The Performance Problem

Creating a new monster involves:
- Loading 3D models and textures (200ms)
- Initializing AI behavior (150ms)
- Loading animations (100ms)
- Setting up effects (50ms)
- **Total: 500ms per monster**

Spawning 50 monsters = 25 seconds (too slow!)

## Requirements

1. **Enemy Types**:
   - Goblins (scout, warrior, shaman variants)
   - Dragons (fire, ice, poison variants)
   - Zombies (walker, runner, tank variants)

2. **Efficient Solution**:
   - Create ONE master enemy of each type at startup (expensive, but only once)
   - Spawn new enemies by COPYING the master (fast!)
   - Each spawned enemy should be independent

3. **Customization**:
   - Modify position, health, damage without affecting other copies
   - Handle deep vs shallow copying correctly

## Your Task

1. Identify which creational pattern solves this problem
2. Implement 2-3 enemy types using the pattern
3. Create a demo showing:
   - Creating master prototypes (slow)
   - Spawning copies (fast)
   - Independent customization
   - Performance benefit

## Hints

- This is about creating objects by COPYING existing ones
- Think about object cloning
- Consider Java's `Cloneable` interface
- Pattern name sounds like "original model to copy from"

## Success Criteria

- Proper pattern implementation
- Show performance benefit
- Spawned enemies are independent
- Clean, working code
- Demo shows pattern benefits

Good luck!