# Prototype Design Pattern

## 1. Introduction

The **Prototype Design Pattern** is a creational design pattern that allows us to create new objects by copying or cloning existing objects instead of creating them from scratch.

It is useful when object creation is expensive or when we need multiple objects with similar properties.

**Main Idea:** Create a new object by copying an existing object (prototype).

---

## 2. Purpose of Prototype Design Pattern

The main purposes of this pattern are:

- Create new objects by cloning existing objects.
- Avoid repeated object initialization.
- Reduce the cost of creating complex objects.
- Create objects without depending on their specific classes.
- Provide flexibility when creating objects with similar properties.

---

## 3. Real-Life Analogy

### Photocopy Machine

Imagine you have an important document.

Instead of writing the entire document again and again, you can use a photocopy machine to create multiple copies of the original document.

1. You create an original document.
2. You place it in the photocopy machine.
3. The machine creates a copy.
4. You can modify the copied document without changing the original.

This is similar to the Prototype Design Pattern.

The original document acts as the **Prototype**, and the copied documents act as **Cloned Objects**.

---

## 4. Problem Without Prototype Design Pattern

Suppose we are developing a student management system.

We need to create multiple student objects with similar information.

Without Prototype, we might initialize every object separately.

```java
class Student {

    String name;
    String department;
    int semester;

    Student(String name, String department, int semester) {
        this.name = name;
        this.department = department;
        this.semester = semester;
    }
}

public class Main {

    public static void main(String[] args) {

        Student s1 = new Student("Rahim", "CSE", 4);
        Student s2 = new Student("Karim", "CSE", 4);
        Student s3 = new Student("Hasan", "CSE", 4);

    }
}
```

### Problems

- Repeated object initialization.
- Difficult to manage complex objects.
- Repeated configuration for similar objects.
- More effort when objects contain many properties.

**Solution:** Use Prototype Design Pattern to create new objects by cloning an existing object.

---

## 5. Structure of Prototype Design Pattern

The pattern generally consists of the following participants:

| Participant | Responsibility |
|---|---|
| Prototype | Defines a common cloning interface. |
| Concrete Prototype | Implements the cloning operation. |
| Client | Creates new objects by requesting copies of existing prototypes. |

### UML Structure

```text
             Client
                |
                v
        +----------------+
        |   Prototype    |
        +----------------+
        | clone()        |
        +----------------+
                ^
                |
        +----------------+
        | Concrete       |
        | Prototype      |
        +----------------+
        | clone()        |
        +----------------+
                |
                v
          Cloned Object
```

---

## 6. Java Implementation

We will implement the Prototype Design Pattern using a Student Management System.

### Step 1: Create the Prototype Interface

Create an interface named `Prototype` with a `clone()` method.

```java
interface Prototype {
    Prototype clone();
}
```

This interface defines the cloning operation that concrete prototypes must implement.

### Step 2: Create the Concrete Prototype

Create a `Student` class that implements the Prototype interface.

```java
class Student implements Prototype {

    String name;
    String department;
    int semester;

    Student(String name, String department, int semester) {
        this.name = name;
        this.department = department;
        this.semester = semester;
    }

    @Override
    public Student clone() {

        return new Student(
            this.name,
            this.department,
            this.semester
        );
    }

    public void display() {

        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Semester: " + semester);
    }
}
```

**Explanation:**

- `Student` implements the Prototype interface.
- The `clone()` method creates a new Student object.
- The new object receives the values of the original object.
- Changes to the cloned object's fields do not affect the original object's fields in this example.

### Step 3: Create the Main Class (Client)

The client creates an original object and uses its `clone()` method to create copies.

```java
public class Main {

    public static void main(String[] args) {

        // Create original student
        Student original = new Student(
            "Rahim",
            "CSE",
            4
        );

        // Clone the original student
        Student copy = original.clone();

        // Modify cloned object
        copy.name = "Karim";
        copy.semester = 5;

        System.out.println("Original Student:");
        original.display();

        System.out.println("\nCloned Student:");
        copy.display();
    }
}
```

---

## 7. Expected Output

```text
Original Student:
Name: Rahim
Department: CSE
Semester: 4

Cloned Student:
Name: Karim
Department: CSE
Semester: 5
```

Notice that modifying the cloned student's name and semester does not change the original student.

---

## 8. Execution Flow

The execution process works as follows:

```text
        Client
           |
           v
   Create Original Object
           |
           v
   Student original
   Name: Rahim
   Department: CSE
   Semester: 4
           |
           v
      clone()
           |
           v
   Create New Object
           |
           v
   Student copy
   Name: Rahim
   Department: CSE
   Semester: 4
           |
           v
   Modify Cloned Object
           |
           v
   Student copy
   Name: Karim
   Department: CSE
   Semester: 5
```

The original object remains unchanged.

---

## 9. Types of Cloning

There are two important types of cloning.

### A. Shallow Copy

A shallow copy creates a new object but copies references to nested objects rather than creating independent copies of them.

**Example:**

```java
class Address {
    String city;

    Address(String city) {
        this.city = city;
    }
}

class Student {

    String name;
    Address address;

    Student shallowCopy() {

        Student copy = new Student();

        copy.name = this.name;
        copy.address = this.address;

        return copy;
    }

    Student() {}
}
```

In this example:

- A new Student object is created.
- The name is copied.
- Both Student objects share the same Address object.
- Changing the shared address affects both students.

### B. Deep Copy

A deep copy creates a new object and also creates independent copies of its nested mutable objects.

**Example:**

```java
class Student {

    String name;
    Address address;

    Student deepCopy() {

        Student copy = new Student();

        copy.name = this.name;
        copy.address = new Address(this.address.city);

        return copy;
    }

    Student() {}
}
```

In this example:

- A new Student object is created.
- A new Address object is also created.
- Both objects have independent addresses.
- Changing one address does not affect the other.

### Shallow Copy vs Deep Copy

| Shallow Copy | Deep Copy |
|---|---|
| Creates a new main object. | Creates a new main object. |
| Copies nested object references. | Copies nested objects independently. |
| Nested objects may be shared. | Nested objects are not shared. |
| Faster and simpler. | Requires more work. |

---

## 10. Advantages

1. **Faster Object Creation:** Creates objects by copying existing objects.
2. **Reduced Initialization:** Avoids repeatedly initializing similar objects.
3. **Flexibility:** New objects can be created without knowing their exact implementation.
4. **Reduced Code Duplication:** Common object configurations can be reused.
5. **Useful for Complex Objects:** Helps when object creation requires many steps or expensive operations.

---

## 11. Disadvantages

1. **Cloning Complexity:** Deep copying complex objects can be difficult.
2. **Reference Problems:** Shallow copying may cause unintended shared references.
3. **Maintenance:** Changes to object structures may require changes to cloning logic.
4. **Circular References:** Deep copying objects with circular references requires special handling.

---

## 12. When to Use Prototype Design Pattern

Use this pattern when:

- Object creation is expensive.
- Many objects have similar configurations.
- You need to create copies of existing objects.
- You want to avoid repeated initialization.
- You need to create objects without depending on their concrete classes.

### When Not to Use

Avoid this pattern when:

- Objects are simple and inexpensive to create.
- Object cloning is more complicated than normal construction.
- The object contains complex references that are difficult to copy correctly.
- There is no real need to duplicate existing objects.

---

## 13. Real-World Applications

The Prototype Design Pattern is commonly used in:

1. **Document Editors:** Creating copies of existing documents.
2. **Game Development:** Cloning characters, enemies, and game objects.
3. **Graphic Editors:** Duplicating shapes and design elements.
4. **Configuration Systems:** Creating objects from predefined configurations.
5. **Database Applications:** Duplicating existing records or templates.
6. **Object Caching:** Reusing previously initialized object templates.

---

## 14. Comparison with Other Creational Design Patterns

| Design Pattern | Main Purpose |
|---|---|
| Prototype | Creates objects by cloning existing objects. |
| Factory Method | Creates objects through a factory method. |
| Abstract Factory | Creates families of related objects. |
| Builder | Constructs complex objects step by step. |
| Singleton | Ensures only one instance of a class exists. |

### Prototype vs Factory Method

- **Prototype:** Creates a new object by copying an existing object.
- **Factory Method:** Creates an object through a method that determines which class to instantiate.

### Prototype vs Builder

- **Prototype:** Creates objects by cloning existing instances.
- **Builder:** Creates complex objects step by step.

---

## 15. Important Points for Exams

- Prototype is a **Creational Design Pattern**.
- It creates new objects by cloning existing objects.
- The existing object is called the Prototype.
- The `clone()` method is used to create a copy.
- It reduces repeated object initialization.
- It supports shallow copy and deep copy.
- It is useful when object creation is expensive.

**Key Concept:** Instead of creating a new object from scratch, create a copy of an existing object.

---

## 16. Conclusion

The Prototype Design Pattern provides an efficient way to create new objects by cloning existing objects.

It is particularly useful when objects have similar configurations or when creating objects from scratch is expensive.

By using cloning, we can reduce repeated initialization and make object creation more flexible.

**In Simple Words:** Create one original object and make copies whenever you need similar objects.