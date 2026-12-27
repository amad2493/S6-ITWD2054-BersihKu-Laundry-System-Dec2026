# BersihKu Laundry Management System (Sem 6, ITWD2054, Dec 2026)

A Java Swing desktop application built for my **Object-Oriented Programming (ITWD2054)** assignment at UNITAR International University.

It allows staff to create laundry orders, calculate itemized charges (including optional membership discounts and express service fees), generate receipts, and search or update existing order statuses.

## UML Class Diagram

![BersihKu UML Class Diagram](docs/BersihKu_UML_Class_Diagram.png)

## Features

- Create customer orders with multiple laundry services (`Wash & Fold`, `Dry Cleaning`, `Ironing`).
- Automatic pricing calculation with optional **10% member discount** and **+RM 10.00 express service fee**.
- Unique order ID generation (`BK0001`, `BK0002`, etc.) and receipt output.
- Search existing orders and update order status through a tabbed Swing GUI.
- Input validation using a custom checked exception (`InvalidInputException`).

## Project Structure & OOP Concepts

All source files live in `src/bersihku/`:

| File | Role / OOP Concept |
| --- | --- |
| `ServiceItem.java` | Abstract base class defining `calculateCharge()` and `getDescription()` |
| `WashFold.java` | Concrete subclass of `ServiceItem` (weight-based service) |
| `DryCleaning.java` | Concrete subclass of `ServiceItem` (piece-based service) |
| `Ironing.java` | Concrete subclass of `ServiceItem` (piece-based service) |
| `Discountable.java` | Interface defining discount behavior |
| `Customer.java` | Stores customer name, phone number, and membership status |
| `LaundryOrder.java` | Implements `Discountable`; composes `Customer` and `ArrayList<ServiceItem>`; demonstrates method overloading (`addItem`) |
| `OrderManager.java` | Manages in-memory order storage, lookup, and status updates |
| `InvalidInputException.java` | Custom exception for input and order validation |
| `LaundryGUI.java` | Java Swing graphical interface (`Create Order` and `Find / Update Order` tabs) |

## How to Compile and Run

Requires a JDK (Java 8 or newer) installed locally.

From the repository root:

```bash
javac -d out src/bersihku/*.java
java -cp out bersihku.LaundryGUI
```
