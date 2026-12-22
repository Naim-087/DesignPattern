# Chain of Responsibility Design Pattern

## 1. Introduction

The **Chain of Responsibility** is a behavioral design pattern that allows a request to pass through a chain of handler objects until one of them handles the request.

Instead of sending a request directly to a specific object, the sender passes it to the first handler. Each handler either processes the request or forwards it to the next handler in the chain.

**Main Idea:** Give multiple objects the opportunity to handle a request without the sender knowing which object will handle it.

---

## 2. Purpose of Chain of Responsibility

The main purposes of this pattern are:

- Reduce coupling between the sender and receiver.
- Allow multiple objects to handle a request.
- Pass requests through a sequence of handlers.
- Give flexibility to change or extend the handling process.
- Avoid complex conditional statements such as multiple `if-else` blocks.

---

## 3. Real-Life Analogy

### Customer Support System

Imagine contacting a company's customer support system.

Your request may pass through different support levels:

1. **Level 1 Support:** Handles basic problems.
2. **Level 2 Support:** Handles technical problems.
3. **Manager:** Handles serious complaints.
4. **Final Authority:** Handles complex unresolved issues.

If one level cannot solve the problem, it forwards the request to the next level.

This is exactly how the Chain of Responsibility pattern works.

---

## 4. Problem Without Chain of Responsibility

Suppose we are developing a customer support system.

Without this pattern, we might write multiple conditional statements to determine which employee should handle a request.

```java
public class SupportSystem {

    public void handleRequest(String request) {

        if (request.equals("Basic")) {
            System.out.println("Level 1 handles the request");
        }
        else if (request.equals("Technical")) {
            System.out.println("Level 2 handles the request");
        }
        else if (request.equals("Complaint")) {
            System.out.println("Manager handles the request");
        }
        else {
            System.out.println("Request cannot be handled");
        }
    }
}
```

### Problems

- Too many conditional statements.
- Difficult to add new support levels.
- High dependency on the handling logic.
- Modifying the system becomes difficult as it grows.

**Solution:** Use the Chain of Responsibility pattern to distribute the request-handling responsibilities among different handler objects.

---

## 5. Structure of Chain of Responsibility

The pattern generally consists of the following participants:

| Participant | Responsibility |
|---|---|
| Handler | Defines a common interface for handling requests and forwarding them. |
| Concrete Handler | Implements the actual request-handling logic. |
| Client | Creates the chain and sends requests to the first handler. |

### UML Structure

```text
             Client
                |
                v
        +----------------+
        |    Handler     |
        +----------------+
        | nextHandler    |
        +----------------+
        | setNext()      |
        | handleRequest()|
        +----------------+
                ^
                |
       +--------+--------+
       |        |        |
       v        v        v
   Handler1 Handler2 Handler3
       |        |        |
       +--------+--------+
          Request Chain
```

---

## 6. Java Implementation

We will implement a customer support system using the Chain of Responsibility pattern.

### Step 1: Create the Handler Abstract Class

The Handler class defines the common structure for all support handlers.

It contains:
- A reference to the next handler.
- A method to set the next handler.
- A method to forward requests.

```java
abstract class SupportHandler {

    protected SupportHandler nextHandler;

    public void setNextHandler(SupportHandler nextHandler) {
        this.nextHandler = nextHandler;
    }

    public abstract void handleRequest(String request);
}
```

### Step 2: Create Level 1 Support

Level 1 handles basic requests. If it cannot handle the request, it forwards it to the next handler.

```java
class Level1Support extends SupportHandler {

    @Override
    public void handleRequest(String request) {

        if (request.equalsIgnoreCase("Basic")) {

            System.out.println(
                "Level 1 Support handles the basic request."
            );

        } else if (nextHandler != null) {

            nextHandler.handleRequest(request);

        }
    }
}
```

### Step 3: Create Level 2 Support

Level 2 handles technical requests.

```java
class Level2Support extends SupportHandler {

    @Override
    public void handleRequest(String request) {

        if (request.equalsIgnoreCase("Technical")) {

            System.out.println(
                "Level 2 Support handles the technical request."
            );

        } else if (nextHandler != null) {

            nextHandler.handleRequest(request);

        }
    }
}
```

### Step 4: Create Manager Support

The Manager handles complaint requests.

```java
class ManagerSupport extends SupportHandler {

    @Override
    public void handleRequest(String request) {

        if (request.equalsIgnoreCase("Complaint")) {

            System.out.println(
                "Manager handles the complaint."
            );

        } else if (nextHandler != null) {

            nextHandler.handleRequest(request);

        } else {

            System.out.println(
                "No handler available for this request."
            );

        }
    }
}
```

### Step 5: Create the Main Class (Client)

The client creates the chain by connecting the handlers.

```java
public class Main {

    public static void main(String[] args) {

        // Create handlers
        SupportHandler level1 = new Level1Support();
        SupportHandler level2 = new Level2Support();
        SupportHandler manager = new ManagerSupport();

        // Build the chain
        level1.setNextHandler(level2);
        level2.setNextHandler(manager);

        // Send requests
        level1.handleRequest("Basic");
        level1.handleRequest("Technical");
        level1.handleRequest("Complaint");
        level1.handleRequest("Other");
    }
}
```

---

## 7. Expected Output

```text
Level 1 Support handles the basic request.
Level 2 Support handles the technical request.
Manager handles the complaint.
No handler available for this request.
```

---

## 8. Execution Flow

The execution process works as follows:

**Request 1: Basic**

```text
Client
  |
  v
Level 1 Support
  |
  v
Request Handled
```

**Request 2: Technical**

```text
Client
  |
  v
Level 1 Support
  |
  | Cannot Handle
  v
Level 2 Support
  |
  v
Request Handled
```

**Request 3: Complaint**

```text
Client
  |
  v
Level 1 Support
  |
  | Cannot Handle
  v
Level 2 Support
  |
  | Cannot Handle
  v
Manager Support
  |
  v
Request Handled
```

**Request 4: Other**

```text
Client
  |
  v
Level 1 Support
  |
  v
Level 2 Support
  |
  v
Manager Support
  |
  v
No Handler Available
```

---

## 9. Advantages

1. **Loose Coupling:** The sender does not need to know which handler will process the request.
2. **Flexibility:** Handlers can be added, removed, or reordered easily.
3. **Single Responsibility:** Each handler focuses on a specific type of request.
4. **Extensibility:** New handlers can be introduced without modifying existing handlers.
5. **Maintainability:** Request-handling logic is distributed among separate classes.

---

## 10. Disadvantages

1. **Request May Remain Unhandled:** A request might reach the end of the chain without being processed.
2. **Debugging Difficulty:** It can be difficult to identify which handler processed a request.
3. **Performance Overhead:** A request may pass through multiple handlers before reaching the correct one.
4. **Complex Chain:** Managing a large number of handlers can make the system difficult to understand.

---

## 11. When to Use Chain of Responsibility

Use this pattern when:

- Multiple objects may handle the same request.
- The appropriate handler is not known in advance.
- You want to avoid tightly coupling the sender to a receiver.
- You need to process requests through multiple stages.
- You want to dynamically change the order of request handlers.

### When Not to Use

Avoid this pattern when:

- There is only one fixed handler.
- Every request must be handled by a specific object.
- The chain becomes unnecessarily complicated.
- Request-handling order is difficult to manage.

---

## 12. Real-World Applications

The Chain of Responsibility pattern is commonly used in:

1. **Java Servlet Filters:** HTTP requests pass through multiple filters before reaching the target resource.
2. **Logging Systems:** Log messages pass through different logging handlers.
3. **Authentication Systems:** Requests pass through authentication and authorization checks.
4. **Customer Support:** Customer requests move through different support levels.
5. **Exception Handling:** Exceptions may be passed through different handling mechanisms.
6. **Middleware:** Requests pass through multiple middleware components in web applications.

---

## 13. Comparison with Other Design Patterns

| Design Pattern | Main Purpose |
|---|---|
| Chain of Responsibility | Passes requests through a chain of handlers. |
| Observer | Notifies multiple objects when an object's state changes. |
| Command | Encapsulates a request as an object. |
| Strategy | Allows different algorithms to be selected dynamically. |
| Decorator | Adds additional responsibilities to an object dynamically. |
| Mediator | Centralizes communication between multiple objects. |

### Chain of Responsibility vs Command

- **Chain of Responsibility:** Focuses on finding an appropriate handler for a request.
- **Command:** Focuses on encapsulating a request into a separate object.

### Chain of Responsibility vs Decorator

- **Chain of Responsibility:** A handler may process or forward a request.
- **Decorator:** Each decorator adds behavior to an object, usually forwarding operations to the wrapped object.

---

## 14. Important Points for Exams

- Chain of Responsibility is a **Behavioral Design Pattern**.
- It allows multiple objects to handle a request.
- The request travels through a chain of handler objects.
- Each handler decides whether to process or forward the request.
- The sender does not need to know the final receiver.
- It promotes loose coupling between the sender and receiver.
- It can eliminate complex conditional statements.

**Key Concept:** A request is passed from one handler to another until an appropriate handler processes it or the chain ends.

---

## 15. Conclusion

The Chain of Responsibility is a behavioral design pattern that provides a flexible way to handle requests.

It allows multiple handler objects to process a request without tightly coupling the sender to a particular receiver.

By organizing handlers into a chain, the system becomes more flexible, maintainable, and extensible.

**In Simple Words:** Instead of one object handling everything, multiple objects take responsibility for handling requests one by one.
