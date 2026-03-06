# Library Management System (Console-Based)

## Overview

The **Library Management System** is a simple console-based Java application designed to manage basic library operations.
The system allows librarians to manage books, register members, track borrowing and returning of books, and generate reports.

The application runs entirely **in memory** using Java collections and does not use any database or file system.

---

## Features

### 1. Add Book

Allows the admin to add a new book to the library.
Each book contains:

* Book ID (Unique)
* Title
* Author
* Number of Copies

### 2. Register Member

Registers a new library member with:

* Member ID (Unique)
* Member Name

### 3. Borrow Book

Members can borrow books with the following rules:

* A member can borrow **maximum 3 books** at a time
* Book must have available copies
* Borrow date is recorded automatically
* Same book cannot be borrowed twice by the same member

### 4. Return Book

Members can return borrowed books.
If the return is overdue:

* Borrow period: **14 days**
* Fine: **₹2 per overdue day**

### 5. Search Book

Search books using:

* Title
* Author
  Partial keyword search is supported.

### 6. Member Report

Displays all books borrowed by a specific member including:

* Borrow Date
* Due Date

### 7. Book Report

Shows the availability status of a book including:

* Total copies
* Available copies
* Members currently borrowing the book

### 8. Top Borrowers

Lists members sorted by the **total number of books borrowed** in descending order.

---

## Technologies Used

* Java
* Java Collections (ArrayList)
* LocalDate API
* Object-Oriented Programming (OOP)

---

## Project Structure

```
LibraryManagementSystem
│
├── Main.java
├── service
│   └── LibraryService.java
│
├── model
│   ├── Book.java
│   ├── Member.java
│   └── BorrowRecord.java
```

---

## How to Run the Project

1. Clone the repository

```
git clone https://github.com/nirmala1610/Library-Management-System-Console.git
```

2. Open the project in any Java IDE (Eclipse / IntelliJ / VS Code)

3. Compile and run the `Main.java` file

4. Use the console menu to perform operations.

---

## System Constraints

* The system operates entirely **in memory**
* No **database** or **file storage**
* All operations are **menu-driven via console**
* Book IDs and Member IDs must be unique
* Available copies decrease when borrowed and increase when returned

---

## Sample Menu

```
1. Add Book
2. Register Member
3. Borrow Book
4. Return Book
5. Search Book
6. Member Report
7. Book Report
8. Top Borrowers
9. Exit
```

---

## Future Improvements

* Add database support (MySQL)
* Create GUI using JavaFX or Swing
* Add user authentication
* Convert system into a web application

---

## Author

Developed as part of a Java console project for learning **Object-Oriented Programming and system design concepts**.
