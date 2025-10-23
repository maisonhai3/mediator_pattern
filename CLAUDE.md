# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

This is a Java educational project demonstrating the **Mediator Design Pattern** through a chat room implementation. The mediator pattern centralizes communication between objects, preventing them from referring to each other explicitly.

## Architecture

### Mediator Pattern Implementation

The project implements the classic Mediator pattern with these key components:

- **ChatRoomMediator** (interface): Defines the contract for mediator operations (`addUser`, `removeUser`, `sendMessage`)
- **ChatRoom** (concrete mediator): Implements the mediator interface, maintains the list of users, and coordinates message distribution
- **User** (colleague): Communicates only through the mediator, never directly with other users

**Key architectural principle**: Users don't hold references to each other. All communication flows through the `ChatRoomMediator`, which broadcasts messages to all users except the sender (see `ChatRoom.java:26-32`).

### Supporting Utilities

- **IO**: Wrapper class for console output (abstracts `System.out.println`)
- **MemoryMonitor**: Provides runtime memory usage diagnostics and forced garbage collection

## Development Commands

### Build and Run

This project uses IntelliJ IDEA configuration (`.iml` file) but has no build automation (Maven/Gradle).

To compile and run from command line:
```bash
# Compile all Java files
javac -d out src/Main.java src/IO.java src/MemoryMonitor.java src/ChatRoom/*.java

# Run the main class
java -cp out Main
```

### Using IntelliJ IDEA

The project is configured for IntelliJ IDEA:
- Open the project directory in IntelliJ
- Run `Main.java` directly using the IDE's run configuration

## Code Structure Notes

### Main.java Entry Point

`Main.java` uses Java's modern main method syntax (`void main()` without class/static/String[] args). This requires Java 21+ with preview features enabled.

### Package Organization

```
src/
├── Main.java              # Entry point, demonstrates pattern usage
├── IO.java                # Output utility
├── MemoryMonitor.java     # Memory diagnostics utility
└── ChatRoom/              # Mediator pattern implementation
    ├── ChatRoomMediator.java  # Mediator interface
    ├── ChatRoom.java          # Concrete mediator
    └── User.java              # Colleague class
```

### Import Pattern

Note that `User.java:17` imports the top-level `IO` class despite being in the `ChatRoom` package. All files use default package imports for utility classes.

## Memory Monitoring

The application includes memory usage tracking at key lifecycle points:
- Application start
- After object creation
- Before/after garbage collection

This is for educational purposes to observe object lifecycle and garbage collection behavior.
