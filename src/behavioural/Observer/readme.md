# Observer Design Pattern

A complete guide to the **Observer Design Pattern** with real-life analogy, structure, Java implementation, advantages, disadvantages, and practical applications.

## Table of Contents

1. [Introduction](#1-introduction)
2. [Definition](#2-definition)
3. [Purpose](#3-purpose)
4. [Problem Observer Solves](#4-problem-observer-solves)
5. [Real-Life Analogy](#5-real-life-analogy)
6. [How It Works](#6-how-it-works)
7. [Structure and Participants](#7-structure-and-participants)
8. [Java Implementation](#8-java-implementation)
9. [Execution Flow](#9-execution-flow)
10. [Advantages](#10-advantages)
11. [Disadvantages](#11-disadvantages)
12. [When to Use Observer](#12-when-to-use-observer)
13. [When Not to Use Observer](#13-when-not-to-use-observer)
14. [Observer vs. Other Patterns](#14-observer-vs-other-patterns)
15. [Real-World Applications](#15-real-world-applications)
16. [Key Concepts](#16-key-concepts)
17. [Quick Exam Summary](#17-quick-exam-summary)

---

## 1. Introduction

In software development, sometimes multiple objects need to be informed when the state of another object changes.

For example, imagine a news application where multiple users subscribe to a news channel. Whenever new news is published, all subscribed users should receive a notification automatically.

If the news channel needs to communicate with every subscriber directly, the system becomes difficult to manage.

The **Observer Design Pattern** solves this problem by establishing a one-to-many relationship between objects.

## 2. Definition

The **Observer Design Pattern** is a behavioral design pattern that defines a one-to-many dependency between objects so that when one object changes its state, all its dependent objects are automatically notified and updated.

**In simple words:**

> When one object changes, all its registered observers are automatically notified.

The object being observed is called the **Subject**, and the objects receiving notifications are called **Observers**.

## 3. Purpose

The main purposes of the Observer Pattern are:

- Establish a one-to-many relationship between objects.
- Automatically notify dependent objects when the subject changes.
- Reduce direct dependencies between the subject and observers.
- Allow observers to subscribe and unsubscribe dynamically.
- Keep multiple objects synchronized with changes in another object.
- Support event-driven communication between objects.

## 4. Problem Observer Solves

Imagine a news application.

A news channel publishes updates, and many users subscribe to receive notifications.

Without the Observer Pattern, the news channel may need to maintain separate notification logic for every user.

```java
user1.receiveNews("New technology update");
user2.receiveNews("New technology update");
user3.receiveNews("New technology update");
```

This creates several problems:

- The news channel needs to know every subscriber.
- Adding a new subscriber may require modifying notification logic.
- Removing subscribers becomes difficult.
- The subject becomes tightly coupled to specific user classes.

**Solution:** Use the Observer Pattern.

The news channel maintains a list of registered observers. Whenever new news is published, it automatically notifies all registered observers.

```java
newsChannel.publishNews("New technology update");
```

The channel does not need to know the internal details of each subscriber.

## 5. Real-Life Analogy

### YouTube Channel Subscription

Imagine subscribing to a YouTube channel.

- A YouTube channel publishes a new video.
- Subscribers receive notifications.
- A subscriber can unsubscribe at any time.
- The channel does not need to manually contact every subscriber.

| Real-Life Concept | Observer Pattern |
|---|---|
| YouTube channel | Subject |
| Subscribers | Observers |
| Subscribe button | Register observer |
| Unsubscribe button | Remove observer |
| New video published | State change / event |
| Notification sent | Notify observers |

**Important:** The channel acts as the subject, and the subscribers act as observers.

When a new video is published, all registered subscribers are notified automatically.

## 6. How It Works

The Observer Pattern generally involves four main steps:

1. **Register:** An observer subscribes to the subject.
2. **State Change:** The subject's state changes.
3. **Notification:** The subject notifies all registered observers.
4. **Update:** Each observer receives the notification and updates itself.

### Basic Structure

```text
             SUBJECT
                |
                | maintains observer list
                |
        -------------------
        |        |        |
        v        v        v
    Observer1 Observer2 Observer3

        Subject state changes
                |
                v
        Notify all observers
                |
                v
        All observers update
```

### Main Operations

| Operation | Purpose |
|---|---|
| `registerObserver()` | Adds an observer |
| `removeObserver()` | Removes an observer |
| `notifyObservers()` | Notifies all registered observers |
| `update()` | Receives the notification |

## 7. Structure and Participants

| Participant | Responsibility |
|---|---|
| Subject | Maintains a collection of observers and provides registration, removal, and notification methods |
| Concrete Subject | Stores the actual state and notifies observers when that state changes |
| Observer | Defines an update method for receiving notifications |
| Concrete Observer | Implements the update method and reacts to notifications |

### Important Relationships

- A Subject maintains references to its registered Observers.
- Multiple Observers can subscribe to one Subject.
- The Subject communicates through the Observer interface.
- Observers can register or unregister dynamically.
- The Subject does not need to know the internal implementation of each Observer.

## 8. Java Implementation

Let's implement the Observer Pattern using a News Channel example.

### Step 1: Create the Observer Interface

**Observer.java**

```java
public interface Observer {

    void update(String news);
}
```

This interface defines the update method that every observer must implement.

### Step 2: Create the Subject Interface

**Subject.java**

```java
public interface Subject {

    void registerObserver(Observer observer);

    void removeObserver(Observer observer);

    void notifyObservers();
}
```

This interface defines the operations required to manage observers.

### Step 3: Create the Concrete Subject

**NewsChannel.java**

```java
import java.util.ArrayList;
import java.util.List;

public class NewsChannel implements Subject {

    private List<Observer> observers = new ArrayList<>();

    private String news;

    @Override
    public void registerObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {

        for (Observer observer : observers) {
            observer.update(news);
        }
    }

    public void publishNews(String news) {

        this.news = news;

        System.out.println("\nNews Published: " + news);

        notifyObservers();
    }
}
```

**Understanding the Concrete Subject:**

- `observers` stores all registered observers.
- `registerObserver()` adds a subscriber.
- `removeObserver()` removes a subscriber.
- `notifyObservers()` sends the current news to every registered observer.
- `publishNews()` updates the news and triggers notification.

### Step 4: Create Concrete Observers

**Subscriber.java**

```java
public class Subscriber implements Observer {

    private String name;

    public Subscriber(String name) {
        this.name = name;
    }

    @Override
    public void update(String news) {

        System.out.println(
            name + " received notification: " + news
        );
    }
}
```

Each subscriber implements the Observer interface and defines how to react when a notification arrives.

### Step 5: Create the Client Class

**Main.java**

```java
public class Main {

    public static void main(String[] args) {

        // Create the subject
        NewsChannel channel = new NewsChannel();

        // Create observers
        Observer user1 = new Subscriber("Naim");
        Observer user2 = new Subscriber("Rahim");
        Observer user3 = new Subscriber("Karim");

        // Register observers
        channel.registerObserver(user1);
        channel.registerObserver(user2);
        channel.registerObserver(user3);

        // Publish news
        channel.publishNews("New AI technology released!");

        // Remove one observer
        channel.removeObserver(user2);

        // Publish another news update
        channel.publishNews("New software engineering event announced!");
    }
}
```

### Expected Output

```text
News Published: New AI technology released!
Naim received notification: New AI technology released!
Rahim received notification: New AI technology released!
Karim received notification: New AI technology released!

News Published: New software engineering event announced!
Naim received notification: New software engineering event announced!
Karim received notification: New software engineering event announced!
```

Notice that Rahim does not receive the second notification because he was removed from the observer list.

## 9. Execution Flow

When the client executes:

```java
channel.publishNews("New AI technology released!");
```

The following sequence happens:

```text
              MAIN
               |
               v
          NewsChannel
            (Subject)
               |
               | publishNews()
               |
               v
         Update News State
               |
               v
        notifyObservers()
               |
       -------------------
       |        |        |
       v        v        v
    Naim     Rahim     Karim
  Observer  Observer  Observer
       |        |        |
       v        v        v
     update() update() update()
       |        |        |
       v        v        v
    Receive  Receive  Receive
   Notification Notification Notification
```

**Key Observation:** One state change in the Subject automatically triggers notifications to all registered Observers.

## 10. Advantages

1. **Loose Coupling:** Subject and observers communicate through an interface instead of depending on concrete classes.
2. **Dynamic Subscription:** Observers can subscribe or unsubscribe at runtime.
3. **Automatic Notification:** All registered observers receive updates when the subject changes.
4. **Reusability:** Different observers can implement different responses to the same notification.
5. **Extensibility:** New observers can be added without changing the subject's notification logic.
6. **Supports Event-Driven Systems:** Useful when multiple objects need to react to an event.

## 11. Disadvantages

1. **Unexpected Notifications:** An observer may receive updates more frequently than expected.
2. **Performance Issues:** Notifying a large number of observers can be expensive.
3. **Debugging Complexity:** It may be difficult to trace which observer triggered a particular operation.
4. **Notification Order:** The order of observer updates may matter, but should not be assumed unless explicitly controlled.
5. **Memory Management:** If observers are not properly removed, the subject may continue holding references to objects that are no longer needed.

## 12. When to Use Observer

Use the Observer Pattern when:

- Multiple objects need to react to changes in one object.
- You need automatic notifications when an object's state changes.
- Objects should be able to subscribe and unsubscribe dynamically.
- You want to reduce direct dependencies between communicating objects.
- You are building event-driven applications.

**Recognition Trick:**

If a problem statement mentions:

- "Notify all subscribers when something changes."
- "One object needs to inform multiple dependent objects."
- "Users can subscribe and unsubscribe."
- "Multiple objects should automatically update when an event occurs."

Think about the **Observer Design Pattern**.

## 13. When Not to Use Observer

Avoid introducing the Observer Pattern when:

- Only one object needs to receive an update.
- A simple direct method call is sufficient.
- Notification management creates unnecessary complexity.
- The system does not require dynamic subscriptions or independent observers.
- The number of notifications creates performance problems that the design cannot handle.

Remember: The goal is flexible communication between dependent objects, not unnecessary event handling.

## 14. Observer vs. Other Patterns

| Design Pattern | Main Purpose | Key Idea |
|---|---|---|
| Observer | Notify dependent objects about state changes | One-to-many communication |
| Mediator | Centralize communication between multiple objects | Central communication object |
| Strategy | Change an object's algorithm | Interchangeable algorithms |
| Command | Encapsulate a request as an object | Request as an object |
| Singleton | Ensure one instance of a class | Single shared instance |

### Observer vs. Mediator

- **Observer:** One subject notifies multiple observers when its state changes.
- **Mediator:** A central object manages communication between multiple objects.

### Observer vs. Strategy

- **Observer:** Focuses on notification and state changes.
- **Strategy:** Focuses on selecting and replacing algorithms.

## 15. Real-World Applications

| Application | Observer Pattern Example |
|---|---|
| YouTube | Subscribers receive notifications when a channel publishes new videos. |
| Stock Market | Investors or applications receive updates when stock prices change. |
| Weather Application | Multiple displays update when weather information changes. |
| Social Media | Followers receive notifications when new posts are published. |
| GUI Applications | Buttons notify registered listeners when clicked. |
| Notification Systems | Email, SMS, or application notification services react to events. |

These are examples of situations where Observer-style communication can be useful.

## 16. Key Concepts

| Concept | Explanation |
|---|---|
| Behavioral Pattern | Defines communication and interaction between objects. |
| Subject | Object being observed. |
| Observer | Object receiving notifications. |
| One-to-Many Relationship | One subject can have multiple observers. |
| Subscription | Registering an observer with a subject. |
| Unsubscription | Removing an observer from a subject. |
| Notification | Informing registered observers about a change. |
| Loose Coupling | Subject communicates through an observer interface. |

## 17. Quick Exam Summary

**Definition:** Observer is a behavioral design pattern that defines a one-to-many dependency between objects so that when one object's state changes, all its dependent objects are automatically notified and updated.

**Purpose:** To provide automatic notification and synchronization between dependent objects.

**Main Participants:**
1. Subject
2. Concrete Subject
3. Observer
4. Concrete Observer

**Example:** A news channel publishes news and automatically notifies all registered subscribers.

**Advantages:** Loose coupling, automatic notifications, dynamic subscription, reusability, and extensibility.

**Disadvantages:** Notification overhead, debugging complexity, possible memory management issues, and notification-order concerns.

### One-Line Memory Trick

> **Observer = One object changes, many subscribed objects get notified.**

---

## Final Takeaway

The Observer Pattern is useful when multiple objects need to be informed about changes in another object.

Instead of making the Subject communicate directly with every concrete observer, it maintains a list of observers and notifies them through a common interface.

**Remember:** Subject publishes the update; Observers receive the notification.
