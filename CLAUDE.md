# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

This is a Java design patterns learning repository demonstrating Gang of Four (GoF) design patterns with before/after refactoring examples.

## Build Commands

```bash
# Build the project
./gradlew build

# Run the application (main class defined in build.gradle)
./gradlew run

# Clean build artifacts
./gradlew clean
```

Note: The `build.gradle` sourceSets only includes specific directories. To run a different pattern example, modify the `sourceSets` in `build.gradle` to point to the desired before/after directory.

## Code Architecture

### Directory Structure Pattern

Each design pattern follows a consistent `before/after` structure:

```
src/
├── behavioralPattern/
│   └── strategy/
│       ├── before/    # Code with if-else anti-patterns
│       └── after/     # Refactored using Strategy pattern
├── creationalPattern/
│   ├── factory/
│   │   ├── before/    # Duplicated if-else logic
│   │   └── after/     # Factory pattern with interface
│   ├── abstractFactory/
│   └── builder/
└── structural/
    ├── adoptor/
    ├── bridge/
    └── proxy/
```

### Code Convention

- Each pattern has a `Main.java` entry point with runnable examples
- `before/` demonstrates problematic code (duplicated conditionals, tight coupling)
- `after/` shows the refactored solution using the pattern
- Comments with emoji markers (⭐, 🎯, ✨, 😱) highlight key pattern elements and problems
- Pattern tags like `[Strategy Pattern]`, `[Factory Pattern]` annotate which pattern concept applies to each component
