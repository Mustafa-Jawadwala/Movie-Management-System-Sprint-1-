# 🎬 Movie Management System

A **console-based Movie Management System built using Java** that allows users to manage movie records efficiently through a menu-driven application.

The application uses **Java Collections (HashMap)** to store movie records and **Custom Exception Handling** to manage invalid inputs, duplicate movie IDs, missing records, and invalid ticket prices.

---

## 📌 Project Overview

The Movie Management System provides a simple way to perform CRUD operations (Create, Read, Update, Delete) on movie records.

Each movie contains the following information:

- **Movie ID** – Unique identification number
- **Movie Name** – Name of the movie
- **Director Name** – Name of the movie director
- **Genre** – Movie category
- **Ticket Price** – Price of the movie ticket

All movie records are stored in a HashMap, where the Movie ID acts as the key and the Movie object acts as the value.

---

## ✨ Features

| Feature | Description |
|---|---|
| ➕ Add Movie | Add a new movie with complete details |
| 📋 Display Movies | Display all available movie records |
| 🔍 Search Movie | Find a movie using its unique Movie ID |
| ✏️ Update Movie | Modify existing movie information |
| 🗑️ Delete Movie | Remove a movie record using its ID |
| 🎭 Search by Genre | Find movies belonging to a particular genre |
| 🛡️ Exception Handling | Handle invalid IDs, duplicate IDs and invalid prices |

---

## 🖥️ Application Menu

When the application runs, users are presented with the following menu:

```text
===== MOVIE MANAGEMENT SYSTEM =====

1. Add Movie
2. Display All Movies
3. Search Movie
4. Update Movie
5. Delete Movie
6. Search By Genre
7. Exit

Enter Choice:
```

Users can select an operation by entering the corresponding menu number.

---

## 🏗️ How It Works

### 1. HashMap for Data Storage

The application uses Java's `HashMap` collection to store movie records.

```java
static HashMap<Integer, Movie> movies = new HashMap<>();
```

**Storage Structure:**

| Key (Movie ID) | Value (Movie Object) |
|---|---|
| 101 | Avatar, James Cameron, Sci-Fi, ₹250 |
| 102 | Avengers, Russo Brothers, Action, ₹300 |
| 103 | Titanic, James Cameron, Romance, ₹200 |

**Why HashMap?**

- Stores data in key-value pairs.
- Allows quick access to movie records using their IDs.
- Prevents duplicate keys.
- Provides useful methods such as `put()`, `get()`, `remove()` and `containsKey()`.

### 2. Custom Exception Handling

The project implements three custom exceptions to handle application-specific errors.

| Custom Exception | Purpose |
|---|---|
| `MovieNotFoundException` | Triggered when a requested Movie ID does not exist |
| `DuplicateMovieException` | Triggered when an existing Movie ID is added again |
| `InvalidPriceException` | Triggered when the ticket price is zero or negative |

These exceptions extend Java's built-in `Exception` class.

### 3. Input Handling

The application uses the `Scanner` class to accept user input.

It also handles `InputMismatchException` to prevent invalid data types from interrupting the application unexpectedly.

---

## 🔄 Application Workflow

```mermaid
flowchart TD
    A([Start Application]) --> B[Display Main Menu]
    B --> C[/Enter User Choice/]
    C --> D{Select Operation}
    D -->|1| E[Add Movie]
    D -->|2| F[Display All Movies]
    D -->|3| G[Search Movie by ID]
    D -->|4| H[Update Movie]
    D -->|5| I[Delete Movie]
    D -->|6| J[Search by Genre]
    D -->|7| K([Exit Application])
    E --> L[Handle Exceptions]
    F --> B
    G --> L
    H --> L
    I --> L
    J --> B
    L --> B
    D -->|Invalid Choice| B
```

---

## 🛠️ Technologies Used

- **Programming Language:** Java
- **Collection Framework:** HashMap
- **Exception Handling:** Try-Catch and Custom Exceptions
- **Input Handling:** Scanner
- **IDE:** Eclipse IDE

---

## 📂 Project Structure

```text
MovieManagementSystem/
│
├── MovieManagementSystem.java
│
└── README.md
```

The Java source file contains:

- `Movie` class – Stores movie information.
- `MovieNotFoundException` – Handles missing movie records.
- `DuplicateMovieException` – Handles duplicate movie IDs.
- `InvalidPriceException` – Handles invalid ticket prices.
- `MovieManagementSystem` – Contains the main application logic and menu-driven operations.

---

## 🚀 How to Run the Project

### Prerequisites

- Java JDK installed on your system.
- Any Java IDE (Eclipse, IntelliJ IDEA, VS Code) or a terminal.

### Step 1: Clone the Repository

```bash
git clone https://github.com/YOUR-USERNAME/YOUR-REPOSITORY.git
```

### Step 2: Open the Project

Navigate to the downloaded project directory.

### Step 3: Compile the Program

```bash
javac MovieManagementSystem.java
```

### Step 4: Run the Application

```bash
java MovieManagementSystem
```

---

## 📚 Concepts Practiced

This project demonstrates practical implementation of the following Java concepts:

- Classes and Objects
- Constructors
- Encapsulation basics
- Static Variables and Methods
- Java Collections Framework
- HashMap and Map.Entry
- Iteration using Enhanced For Loop
- Custom Exception Creation
- Try-Catch and Multiple Catch Blocks
- Scanner Class
- Menu-Driven Programming
- CRUD Operations

---

## 🎯 Project Objective

The main objective of this project is to understand how Java Collections and Exception Handling can be combined to develop a simple, interactive, and organized data management application.

It serves as a beginner-friendly practical implementation of core Java programming concepts.

---

## 👨‍💻 Author

**Mustafa Jawadwala**

*Java Programming | Learning by Building*

---

⭐ If you find this project useful, feel free to explore the source code and learn from its implementation.

**Thank you for visiting!** 🎬
