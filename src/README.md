# OOP Assignment 1 — Gym Management System

## 1. Project Description

The **Gym Management System** is a Java-based console application developed as part of the Object-Oriented Programming (OOP) course.

The application manages gym memberships by allowing users to create, store, search, remove, and manage gym members. It demonstrates fundamental OOP concepts, including encapsulation, constructors, methods, object interaction, arrays, and exception handling.

The project consists of four Java classes, each responsible for a specific part of the system.

## 2. Project Structure

```text
OOP-Assignment-1/
│
└── src/
    ├── GymMember.java
    ├── Gym.java
    ├── Main.java
    └── GymMemberTest.java
```

### Class Description

| Class | Description |
|---|---|
| `GymMember` | Represents an individual gym member and stores personal and membership information. |
| `Gym` | Manages multiple gym members using an array. Provides methods for adding, searching, removing, and displaying members. |
| `Main` | Entry point of the application. Demonstrates the system's functionality. |
| `GymMemberTest` | Contains test cases to verify the correctness of the application's methods and validation rules. |

## 3. Main Features

- **Member Management:** Create and manage gym member objects.
- **Membership Activation:** Activate or deactivate memberships.
- **Membership Renewal:** Extend membership duration.
- **Discount System:** Apply discounts to monthly membership fees.
- **Member Search:** Find members using their unique IDs.
- **Member Removal:** Remove members from the gym.
- **Statistics:** Calculate average member age and count active memberships.
- **Input Validation:** Prevent invalid values using validation methods.
- **Exception Handling:** Handle invalid inputs through `try-catch` blocks.
- **Testing:** Verify functionality through multiple test cases.

## 4. Technologies Used

- Java 21
- IntelliJ IDEA
- Git
- GitHub

## 5. How to Run the Project

### Requirements

Make sure you have installed:
- Java Development Kit (JDK 21 or later).
- IntelliJ IDEA or another Java-compatible IDE.

### Option 1: Run Using IntelliJ IDEA

1. Clone or download this repository.
2. Open IntelliJ IDEA.
3. Select **File → Open**.
4. Choose the downloaded project folder.
5. Make sure the project SDK is configured to JDK 21.
6. Open `Main.java`.
7. Click the green Run button next to the `main()` method.

### Option 2: Run Using Terminal

Navigate to the `src` directory:

```bash
cd src
```

Compile all Java files:

```bash
javac GymMember.java Gym.java Main.java GymMemberTest.java
```

Run the main application:

```bash
java Main
```

To execute the tests:

```bash
java GymMemberTest
```

## 6. Testing

The `GymMemberTest` class contains test cases covering different scenarios, including:

- Successful object creation.
- Correct member information.
- Unique member IDs.
- Valid and invalid age values.
- Invalid membership fees.
- Membership activation and deactivation.
- Membership renewal.
- Discount calculations.
- Adding members to the gym.
- Searching and removing members.
- Handling gym capacity limits.
- Calculating average member age.

Tests display their results in the console using `PASS` and `FAIL` messages.

## 7. OOP Concepts Demonstrated

This project demonstrates several important Object-Oriented Programming concepts:

**Encapsulation:** Private fields protect member information. Getters and setters provide controlled access to object data.

**Constructors:** Constructors initialize objects with different sets of information. Constructor chaining is demonstrated using `this()`.

**Static Members:** Static variables are used to generate unique member IDs.

**Arrays:** The `Gym` class uses an array to store and manage multiple `GymMember` objects.

**Methods:** Methods define the operations that can be performed on gym members and the gym itself.

**Exception Handling:** Invalid inputs are handled using Java exceptions and `try-catch` blocks.

**Method Overriding:** The `toString()` method is overridden to provide a readable representation of gym members.

## 8. Author

**Dastan Toiganbekov**  
Astana IT University  
Object-Oriented Programming — Assignment 1
    



