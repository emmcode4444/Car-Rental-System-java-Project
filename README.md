
# Car Rental Management System

A Java-based Car Rental Management System developed using
Core Java, Object-Oriented Programming concepts, JDBC and MySQL.

## Project Information

- Course: CAP392 – Java Programming
- Language: Java
- IDE: IntelliJ IDEA
- Database: MySQL
- Database Connectivity: JDBC

## Features

1. Display all cars
2. Display all customers
3. Register new customers
4. Rent a car
5. Return a car
6. View rental history
7. Delete customers
8. Delete cars
9. Update car details
10. Update customer details
11. Exit the application

## Project Structure

src/
│
├── Main/
│   └── Main.java
│
├── model/
│   ├── Car.java
│   ├── Customer.java
│   ├── Person.java
│   └── Rental.java
│
├── operations/
│   ├── Rentable.java
│   └── RentalOperations.java
│
├── database/
│   └── DBConnection.java
│
└── util/
├── RentalReceipt.java
└── RentalNotification.java

## Java Concepts Used

### Object-Oriented Programming

- Encapsulation
- Inheritance
- Polymorphism
- Abstraction

### Core Java

- Classes and Objects
- Constructors
- Method Overloading
- Method Overriding
- Abstract Classes
- Interfaces
- final keyword
- static keyword
- Access Modifiers
- ArrayList
- Exception Handling
- Multithreading
- File Handling
- Packages

## Database

Database name: car_rental_db

Tables:

- cars
- customers
- rentals

The application uses JDBC to connect Java with MySQL.

Database operations include:

- INSERT
- SELECT
- UPDATE
- DELETE
- JOIN
- PreparedStatement
- ResultSet
- Transaction Management

## Database Setup

1. Install MySQL Server and MySQL Workbench.
2. Create a database named car_rental_db.
3. Create the cars, customers and rentals tables.
4. Add the required car records.
5. Configure the database username and password in DBConnection.java.

## MySQL Connector

Add the MySQL Connector/J library to the IntelliJ IDEA project.

## How to Run

1. Open the project in IntelliJ IDEA.
2. Ensure MySQL Server is running.
3. Check the database connection settings.
4. Ensure MySQL Connector/J is added.
5. Open Main.java inside the Main package.
6. Run the main() method.

## File Handling

The application can generate rental receipt text files
after successful car rentals.

## Multithreading

A separate thread is used to display rental confirmation
notifications.

