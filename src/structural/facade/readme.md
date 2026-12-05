# Facade Design Pattern

A complete, beginner-friendly guide to the **Facade Design Pattern** with real-life analogy, concepts, structure, and Java implementation.

## Table of Contents

1. [Introduction](#1-introduction)
2. [Definition](#2-definition)
3. [Purpose](#3-purpose)
4. [Problem Facade Solves](#4-problem-facade-solves)
5. [Real-Life Analogy](#5-real-life-analogy)
6. [How It Works](#6-how-it-works)
7. [Structure and Participants](#7-structure-and-participants)
8. [Java Implementation](#8-java-implementation)
9. [Execution Flow](#9-execution-flow)
10. [Advantages](#10-advantages)
11. [Disadvantages](#11-disadvantages)
12. [When to Use Facade](#12-when-to-use-facade)
13. [When Not to Use Facade](#13-when-not-to-use-facade)
14. [Facade vs. Other Patterns](#14-facade-vs-other-patterns)
15. [Real-World Applications](#15-real-world-applications)
16. [Key Concepts](#16-key-concepts)
17. [Quick Exam Summary](#17-quick-exam-summary)

---

## 1. Introduction

In software development, a system may contain many classes and subsystems that work together to complete a particular task.

If a client needs to communicate with every subsystem directly, the code can become complicated, difficult to maintain, and tightly coupled.

The **Facade Design Pattern** solves this problem by providing one simple interface through which the client can interact with a complex subsystem.

## 2. Definition

The **Facade Design Pattern** is a structural design pattern that provides a simplified, unified interface to a set of interfaces in a subsystem.

**In simple words:**

> Facade provides one simple entry point to interact with a complex system.

The Facade does not remove or replace the subsystem classes. Instead, it coordinates their operations and hides unnecessary implementation details from the client.

## 3. Purpose

The main purposes of the Facade Pattern are:

- Simplify interaction with a complex subsystem.
- Provide a single entry point for common operations.
- Reduce direct dependencies between the client and subsystem classes.
- Hide the order and coordination of internal operations.
- Improve code readability and maintainability.
- Make complex workflows easier to use.

## 4. Problem Facade Solves

Imagine a home-theater system. To watch a movie, several operations may be required:

1. Turn on the television.
2. Turn on the sound system.
3. Set the sound volume.
4. Turn on the media player.
5. Start the movie.

Without a Facade, the client must coordinate every subsystem directly.

```java
tv.on();
soundSystem.on();
soundSystem.setVolume(20);
mediaPlayer.on();
mediaPlayer.play("movie.mp4");
```

This creates several problems:

- The client depends on multiple subsystem classes.
- The client must understand the correct execution sequence.
- Changes in subsystem operations may require changes in client code.
- The client code becomes unnecessarily complicated.

**Solution:** Create a `HomeTheaterFacade` that provides a simple method such as `watchMovie()`.

```java
homeTheater.watchMovie("movie.mp4");
```

Now the client can perform a complex operation through a single method call.

## 5. Real-Life Analogy

### Home-Theater Remote Control

Imagine using a home-theater system containing:

- Television
- Sound system
- Media player

Normally, you would need to control each device separately.

However, a universal remote provides a simplified way to coordinate these devices. You can perform a complex operation without understanding every internal step.

| Real-Life Concept | Facade Pattern |
|---|---|
| Person using the system | Client |
| Universal remote | Facade |
| Television | Subsystem |
| Sound system | Subsystem |
| Media player | Subsystem |
| Watch Movie button | Facade method |

**Important:** The remote does not replace the television, sound system, or media player. It simply provides an easier way to control them.

## 6. How It Works

The Facade Pattern generally involves three main parts:

1. **Client:** Requests an operation from the Facade.
2. **Facade:** Provides a simple interface and coordinates subsystem operations.
3. **Subsystem Classes:** Perform the actual operations.

### Basic Structure

```text
             CLIENT
                |
                | Calls a simple method
                |
                v
          FACADE CLASS
           /    |     \
          /     |      \
         v      v       v
        TV    SOUND   PLAYER
              SYSTEM
```

### Working Process

1. The client creates or receives a Facade object.
2. The client calls a method provided by the Facade.
3. The Facade communicates with the required subsystem objects.
4. The subsystem objects perform their respective operations.
5. The client receives the result or observes the completed operation.

The client does not need to know the internal execution sequence.

## 7. Structure and Participants

| Participant | Responsibility |
|---|---|
| Client | Uses the Facade instead of coordinating subsystem operations directly |
| Facade | Provides a simplified interface and coordinates subsystem calls |
| Subsystem Classes | Contain the actual functionality and perform the operations |

### Important Relationships

- The Facade uses **composition** to hold references to subsystem objects.
- The Facade delegates work to subsystem objects.
- Subsystem classes do not need to know about the Facade.
- The client communicates with the Facade for simplified operations.

## 8. Java Implementation

Let's implement the Home-Theater example step by step.

### Step 1: Create the Subsystem Classes

**Television.java**

```java
public class Television {

    public void on() {
        System.out.println("Television is ON");
    }

    public void off() {
        System.out.println("Television is OFF");
    }
}
```

**SoundSystem.java**

```java
public class SoundSystem {

    public void on() {
        System.out.println("Sound system is ON");
    }

    public void setVolume(int level) {
        System.out.println("Sound volume set to " + level);
    }

    public void off() {
        System.out.println("Sound system is OFF");
    }
}
```

**MediaPlayer.java**

```java
public class MediaPlayer {

    public void on() {
        System.out.println("Media player is ON");
    }

    public void play(String movie) {
        System.out.println("Playing movie: " + movie);
    }

    public void stop() {
        System.out.println("Movie stopped");
    }

    public void off() {
        System.out.println("Media player is OFF");
    }
}
```

Each subsystem class is responsible for its own functionality.

### Step 2: Create the Facade Class

**HomeTheaterFacade.java**

```java
public class HomeTheaterFacade {

    private final Television television;
    private final SoundSystem soundSystem;
    private final MediaPlayer mediaPlayer;

    public HomeTheaterFacade(
            Television television,
            SoundSystem soundSystem,
            MediaPlayer mediaPlayer) {

        this.television = television;
        this.soundSystem = soundSystem;
        this.mediaPlayer = mediaPlayer;
    }

    public void watchMovie(String movie) {

        System.out.println("Preparing home theater...");

        television.on();
        soundSystem.on();
        soundSystem.setVolume(20);
        mediaPlayer.on();
        mediaPlayer.play(movie);
    }

    public void endMovie() {

        System.out.println("Shutting down home theater...");

        mediaPlayer.stop();
        mediaPlayer.off();
        soundSystem.off();
        television.off();
    }
}
```

**Understanding the Facade:**

- It stores references to the subsystem objects.
- `watchMovie()` coordinates the operations needed to start a movie.
- `endMovie()` coordinates the operations needed to shut down the system.
- The client does not need to know the internal execution sequence.

### Step 3: Create the Client Class

**Main.java**

```java
public class Main {

    public static void main(String[] args) {

        // Create subsystem objects
        Television tv = new Television();
        SoundSystem sound = new SoundSystem();
        MediaPlayer player = new MediaPlayer();

        // Create the Facade
        HomeTheaterFacade homeTheater =
                new HomeTheaterFacade(tv, sound, player);

        // Use the simplified interface
        homeTheater.watchMovie("Interstellar.mp4");

        System.out.println();

        homeTheater.endMovie();
    }
}
```

### Expected Output

```text
Preparing home theater...
Television is ON
Sound system is ON
Sound volume set to 20
Media player is ON
Playing movie: Interstellar.mp4

Shutting down home theater...
Movie stopped
Media player is OFF
Sound system is OFF
Television is OFF
```

## 9. Execution Flow

When the client executes:

```java
homeTheater.watchMovie("Interstellar.mp4");
```

The following sequence occurs:

```text
Main (Client)
     |
     | watchMovie("Interstellar.mp4")
     |
     v
HomeTheaterFacade
     |
     +----> Television.on()
     |
     +----> SoundSystem.on()
     |
     +----> SoundSystem.setVolume(20)
     |
     +----> MediaPlayer.on()
     |
     +----> MediaPlayer.play("Interstellar.mp4")
```

**Key Observation:** The Facade coordinates the subsystem operations, but the actual work is performed by the subsystem classes.

## 10. Advantages

1. **Simplifies Usage:** Clients interact with a small and easy-to-understand interface.
2. **Reduces Coupling:** Clients do not need direct dependencies on every subsystem class.
3. **Improves Readability:** Complex operations can be represented by meaningful methods.
4. **Centralizes Coordination:** Common operation sequences are maintained in one place.
5. **Improves Maintainability:** Changes to coordination logic can often be handled inside the Facade.
6. **Supports Layered Architecture:** A Facade can provide a clean entry point between application layers.

## 11. Disadvantages

1. **Large Facade Class:** Adding too many responsibilities can make the Facade difficult to maintain.
2. **Limited Access:** A simple Facade may not expose every subsystem operation required by advanced clients.
3. **Interface Dependency:** Changes to a widely used Facade interface may affect multiple clients.
4. **Extra Layer:** Introducing a Facade for an already simple subsystem may create unnecessary complexity.

A good Facade should coordinate related operations without becoming responsible for the entire business logic.

## 12. When to Use Facade

Use the Facade Pattern when:

- A system contains many classes or subsystems.
- Clients need to perform multiple operations in a particular sequence.
- You want to provide one simple entry point for a complex workflow.
- Client code has become tightly coupled to several subsystem classes.
- You want to create a clean boundary between application modules or layers.

**Recognition Trick:**

If a problem statement says:

- "Provide a simple interface to a complex system."
- "Hide the complexity of multiple subsystems."
- "Allow clients to perform multiple operations through one entry point."

Think about the **Facade Design Pattern**.

## 13. When Not to Use Facade

Avoid using Facade when:

- The subsystem is already simple.
- Clients only need one straightforward operation.
- The Facade would merely forward every method without simplifying anything.
- The Facade would become responsible for unrelated tasks.
- Clients genuinely need detailed control over subsystem operations.

Remember: The goal is simplification, not adding an unnecessary layer.

## 14. Facade vs. Other Patterns

| Design Pattern | Main Purpose | Key Idea |
|---|---|---|
| Facade | Simplifies a complex subsystem | One simple interface |
| Adapter | Makes incompatible interfaces work together | Interface conversion |
| Decorator | Adds responsibilities to an object | Wrap and extend |
| Proxy | Controls access to another object | Access control |
| Composite | Treats individual objects and groups uniformly | Tree structure |

### Facade vs. Adapter

- **Facade:** Provides a simpler interface to a complex subsystem.
- **Adapter:** Converts one interface into another interface expected by the client.

### Facade vs. Decorator

- **Facade:** Simplifies how a client accesses a subsystem.
- **Decorator:** Adds extra behavior to an individual object while preserving its interface.

## 15. Real-World Applications

Facade can be useful in many software applications.

| Application | Example |
|---|---|
| E-commerce | A checkout Facade coordinates inventory, payment, shipping, and order services. |
| Banking | A transfer Facade coordinates account validation, balance checks, and transaction processing. |
| Authentication | An authentication Facade coordinates credential validation, token creation, and session handling. |
| Media Applications | A media Facade coordinates file loading, decoding, and playback. |
| Application Services | A service-layer Facade provides one entry point for a multi-step business workflow. |

These are examples of possible applications. The exact architecture depends on the system's requirements.

## 16. Key Concepts

| Concept | Explanation |
|---|---|
| Structural Pattern | Organizes relationships between classes and objects. |
| Simplified Interface | A smaller, easier interface for clients. |
| Subsystem | A group of classes that perform related operations. |
| Delegation | The Facade forwards work to subsystem objects. |
| Composition | The Facade holds references to subsystem objects. |
| Loose Coupling | The client has fewer direct dependencies on subsystem classes. |

## 17. Quick Exam Summary

**Definition:** Facade is a structural design pattern that provides a unified and simplified interface to a set of interfaces in a subsystem.

**Purpose:** To hide subsystem complexity and make it easier for clients to use.

**Main Participants:**
1. Client
2. Facade
3. Subsystem Classes

**Example:** A Home-Theater Facade coordinates the television, sound system, and media player through simple methods such as `watchMovie()` and `endMovie()`.

**Advantages:** Simplicity, reduced coupling, readability, centralized coordination, and maintainability.

**Disadvantages:** The Facade can become too large, hide useful subsystem features, or introduce an unnecessary layer.

### One-Line Memory Trick

> **Facade = One simple interface for many complex operations.**

---

## Final Takeaway

The Facade Pattern does not add new behavior to an individual object like Decorator, and it does not convert incompatible interfaces like Adapter.

Instead, it **simplifies access to a complex subsystem by providing a unified interface.**
