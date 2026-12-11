# 🚗 Vehicle Management System

<p align="center">
  A Java-based console application for managing vehicle records through CRUD operations, HashMap, Object-Oriented Programming, and Custom Exception Handling.
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Language-Java-orange?style=for-the-badge&logo=openjdk" />
  <img src="https://img.shields.io/badge/Concept-OOP-blue?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Collection-HashMap-red?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Operations-CRUD-green?style=for-the-badge" />
</p>

---

## 📌 Overview

The **Vehicle Management System** is a menu-driven Java console application designed to manage vehicle information efficiently.

It allows users to add, display, search, update, and delete vehicle records using a `HashMap` collection. Each vehicle is identified by a unique Vehicle ID, making record management simple and efficient.

The project demonstrates practical implementation of Java concepts such as Object-Oriented Programming, Collections Framework, Custom Exceptions, and Input Validation.

## ✨ Key Features

| Feature | Description |
|---|---|
| ➕ Add Vehicle | Add a new vehicle with its details. |
| 📋 Display Vehicles | View all registered vehicle records. |
| 🔍 Search Vehicle | Find a vehicle using its unique ID. |
| ✏️ Update Vehicle | Modify existing vehicle information. |
| 🗑️ Delete Vehicle | Remove a vehicle using its ID. |
| 🚘 Search By Type | Find vehicles based on their category or type. |
| 🛡️ Exception Handling | Handle duplicate IDs, missing vehicles, and invalid prices. |

## 🛠️ Technologies & Concepts Used

- **Java:** Core programming language.
- **Object-Oriented Programming:** Classes, objects, and constructors.
- **HashMap:** Stores vehicle records using Vehicle ID as the key.
- **Collections Framework:** Manages and accesses vehicle data.
- **Exception Handling:** Handles runtime and application-specific errors.
- **Scanner:** Accepts user input through the console.
- **CRUD Operations:** Performs Create, Read, Update, and Delete operations.

## ⚙️ How It Works

The application follows a menu-driven approach. Users select an operation, and the corresponding method performs the requested task.

```mermaid
flowchart TD
    A([Start Application]) --> B[Display Main Menu]
    B --> C[Enter Choice]
    C --> D{Select Operation}
    D -->|1| E[Add Vehicle]
    D -->|2| F[Display Vehicles]
    D -->|3| G[Search Vehicle]
    D -->|4| H[Update Vehicle]
    D -->|5| I[Delete Vehicle]
    D -->|6| J[Search By Type]
    D -->|7| K([Exit])
    E --> L[HashMap]
    F --> L
    G --> L
    H --> L
    I --> L
    J --> L
    L --> M[Handle Exceptions]
    M --> B
```

The `do-while` loop keeps displaying the menu until the user selects Exit. A `switch` statement determines which operation should be executed.

## 🚀 Application Operations

### 1. Add Vehicle

Allows users to register a new vehicle by entering:

- Vehicle ID
- Brand Name
- Model Name
- Vehicle Type
- Vehicle Price

**Validation:**
- Checks whether the Vehicle ID already exists.
- Prevents duplicate vehicle records.
- Rejects vehicle prices less than or equal to zero.

### 2. Display All Vehicles

Displays all available vehicle records stored in the HashMap.

If the collection is empty, the application displays an appropriate message.

### 3. Search Vehicle

Searches for a particular vehicle using its unique ID.

The `containsKey()` method checks whether the specified ID exists. If it does not exist, a custom `VehicleNotFoundException` is thrown.

### 4. Update Vehicle

Allows users to modify the information of an existing vehicle.

The system first checks whether the vehicle exists and then updates its details.

### 5. Delete Vehicle

Removes a vehicle record using its Vehicle ID.

The `remove()` method deletes the corresponding entry from the HashMap.

### 6. Search By Type

Allows users to search vehicles based on their type.

The application uses `equalsIgnoreCase()` to compare vehicle types without considering uppercase or lowercase differences.

---

## 🧠 Core Java Concepts Explained

### 1. Object-Oriented Programming (OOP)

The project uses classes and objects to organize vehicle information and application functionality.

**Vehicle Class:** Represents an individual vehicle and stores its attributes:

- `vehicleId`
- `brandName`
- `modelName`
- `vehicleType`
- `price`

**VehicleManagementSystem Class:** Contains the application logic and methods responsible for managing vehicle records.

**Constructor:** Initializes a Vehicle object with the supplied vehicle details.

### 2. HashMap Collection

The project uses:

```java
static HashMap<Integer, Vehicle> vehicles = new HashMap<>();
```

A HashMap stores information in key-value pairs.

In this project:

- **Key:** Vehicle ID (`Integer`)
- **Value:** Vehicle Object (`Vehicle`)

This allows the application to identify and retrieve vehicle records using their unique IDs.

#### HashMap Methods Used

| Method | Purpose |
|---|---|
| `put()` | Adds a vehicle record. |
| `get()` | Retrieves a vehicle using its ID. |
| `containsKey()` | Checks whether a vehicle ID exists. |
| `remove()` | Deletes a vehicle record. |
| `entrySet()` | Retrieves all key-value entries. |
| `values()` | Accesses all stored Vehicle objects. |
| `isEmpty()` | Checks whether the HashMap contains records. |

### 3. CRUD Operations

CRUD stands for Create, Read, Update, and Delete.

These are the four fundamental operations used to manage data.

| CRUD Operation | Project Method | Function |
|---|---|---|
| Create | `addVehicle()` | Adds a new vehicle. |
| Read | `displayVehicles()` / `searchVehicle()` | Displays or retrieves vehicle information. |
| Update | `updateVehicle()` | Modifies vehicle details. |
| Delete | `deleteVehicle()` | Removes a vehicle. |

### 4. Custom Exception Handling

The application defines custom exceptions to handle specific situations.

All three custom exception classes extend Java's built-in `Exception` class.

**VehicleNotFoundException**

Thrown when a requested vehicle ID does not exist.

**DuplicateVehicleException**

Thrown when a user attempts to register a vehicle with an existing ID.

**InvalidPriceException**

Thrown when the entered vehicle price is less than or equal to zero.

Example:

```java
class InvalidPriceException extends Exception {
    InvalidPriceException(String msg) {
        super(msg);
    }
}
```

Usage:

```java
if (price <= 0) {
    throw new InvalidPriceException(
        "Vehicle price must be greater than zero!"
    );
}
```

### 5. try-catch and Multi-catch

The main method uses `try-catch` blocks to handle exceptions without unnecessarily terminating the application.

It also uses multi-catch:

```java
catch (VehicleNotFoundException |
       InvalidPriceException |
       DuplicateVehicleException e) {

    System.out.println("Error: " + e.getMessage());
}
```

This allows multiple related exceptions to be handled in a single catch block.

### 6. InputMismatchException

The `InputMismatchException` handles invalid input types.

For example, if the application expects an integer but the user enters text, the exception is caught and an appropriate message is displayed.

---

## 💻 Application Menu

The application provides the following interactive menu:

```text
===== VEHICLE MANAGEMENT SYSTEM =====

1. Add Vehicle
2. Display All Vehicle
3. Search Vehicle
4. Update Vehicle
5. Delete Vehicle
6. Search By Type
7. Exit

Enter your choice:
```

## 📟 Sample Output

The following are illustrative examples of how the application works.

### Adding a Vehicle

```text
Enter Vehicle ID: 101
Enter Brand Name: Tata
Enter Model Name: Nexon
Enter Vehicle Type: SUV
Enter Vehicle Price: 1200000

Vehicle added successfully!
```

### Displaying Vehicles

```text
Vehicle Id : 101
Brand Name: Tata
Model Name: Nexon
Vehicle Type: SUV
Price: 1200000.0
```

### Searching a Vehicle

```text
Enter Vehicle Id: 101

Vehicle Id : 101
Brand Name: Tata
Model Name: Nexon
Vehicle Type: SUV
Price: 1200000.0
```

### Handling Duplicate Vehicle ID

```text
Enter Vehicle ID: 101

Error: Vehicle ID already exists!
```

### Handling Invalid Price

```text
Enter Vehicle Price: -5000

Error: Vehicle price must be greater than zero!
```

### Searching By Type

```text
Enter Type: SUV

Vehicle Id : 101
Brand Name: Tata
Model Name: Nexon
Vehicle Type: SUV
Price: 1200000.0
```

---

## 📊 Class Relationship

The application uses a Vehicle class to represent vehicle records and a VehicleManagementSystem class to manage the collection.

```mermaid
classDiagram
    class Vehicle {
        +int vehicleId
        +String brandName
        +String modelName
        +String vehicleType
        +double price
        +Vehicle()
        +display()
    }

    class VehicleManagementSystem {
        +HashMap vehicles
        +Scanner sc
        +addVehicle()
        +displayVehicles()
        +searchVehicle()
        +updateVehicle()
        +deleteVehicle()
        +searchByType()
        +main()
    }

    class VehicleNotFoundException
    class DuplicateVehicleException
    class InvalidPriceException

    VehicleManagementSystem --> Vehicle : Manages
    VehicleManagementSystem ..> VehicleNotFoundException : Throws
    VehicleManagementSystem ..> DuplicateVehicleException : Throws
    VehicleManagementSystem ..> InvalidPriceException : Throws
```

---

## ⚡ Getting Started

### Prerequisites

- Java Development Kit (JDK) installed.
- Basic knowledge of Java.
- A Java IDE or terminal.

### Compile the Program

```bash
javac VehicleManagementSystem.java
```

### Run the Program

```bash
java VehicleManagementSystem
```

The Vehicle Management System will start and display its main menu.

---

## 🎯 Learning Objectives

This project was developed to gain practical experience in:

- Understanding Java Object-Oriented Programming.
- Working with the Java Collections Framework.
- Implementing HashMap for record management.
- Performing CRUD operations.
- Creating and handling custom exceptions.
- Applying input validation.
- Developing menu-driven console applications.
- Improving programming logic and problem-solving skills.

## 🔮 Future Improvements

The project can be extended with additional functionality:

- **Database Integration:** Store vehicle records permanently using MySQL or MongoDB.
- **File Handling:** Save and retrieve vehicle information using files.
- **Improved Encapsulation:** Use private fields, getters, and setters.
- **Advanced Search:** Add filtering and sorting options.
- **Vehicle Categories:** Introduce more detailed vehicle classification.
- **GUI Integration:** Build a graphical interface using Java Swing or JavaFX.
- **Better Input Validation:** Improve handling of invalid and unexpected user inputs.

---

## 👨‍💻 Author

Developed as a Java programming project to practice core Java concepts, collections, CRUD operations, and exception handling.

---

<p align="center">
  <b>⭐ If you find this project useful, consider giving the repository a star!</b>
</p>

<p align="center">
  Made with ☕ and Java.
</p>
