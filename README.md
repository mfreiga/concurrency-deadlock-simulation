# Concurrency Deadlock Simulation (Java)

A Java program that demonstrates how deadlocks occur in concurrent programming and how they can be avoided or resolved.  
The project uses multiple threads, synchronized resources, and different strategies to simulate, reproduce, and handle deadlocks.

## Overview
- **Simulation**: two or more threads compete for two shared resources in opposite order → causes a deadlock.
- **Deadlock Detection**: logic to observe that threads are stuck waiting.
- **Resolution Strategies**:
  - consistent lock ordering,
  - `tryLock` with timeout,
  - breaking cycles manually.

This project focuses on **concurrency control**, a key software engineering concept in multi-threaded systems.

## Tech Stack
- Java 17
- Gradle (wrapper included)
- JUnit 5 (tests)

## Architecture and Key Decisions
- **Resource class**: models a shared lockable object.
- **Worker/Task threads**: acquire resources and simulate work.
- **Deadlock simulation**: deliberately acquires locks in different orders.
- **Resolution demo**: alternate code paths show correct use of lock ordering or timeouts.

## Features
- Simulate a deadlock condition with two threads and two resources.
- Detect and report the deadlock.
- Run alternative strategies to prevent or recover from deadlocks.
- Unit tests to verify deadlock-free strategies.

## Getting Started

### Prerequisites
- Java 17 installed
- Terminal with access to `./gradlew`

### Build
```bash
./gradlew build