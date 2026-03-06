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

## Sample Screenshots


<img width="980" height="463" alt="image" src="https://github.com/user-attachments/assets/91a1d18f-c682-4335-bcf9-d74fbe66a07e" />


<img width="995" height="369" alt="image" src="https://github.com/user-attachments/assets/0233c351-ff9e-4d12-9af8-e9ccf0e8d6c5" />



<img width="1011" height="358" alt="image" src="https://github.com/user-attachments/assets/1780deef-513d-43fb-8489-c07b2ec27086" />




<img width="1082" height="342" alt="image" src="https://github.com/user-attachments/assets/86516328-3c40-4a12-a6a2-e38209444ea3" />

<img width="1146" height="398" alt="image" src="https://github.com/user-attachments/assets/30ec4f64-c59f-4855-bc46-102949a715b9" />


<img width="1072" height="393" alt="image" src="https://github.com/user-attachments/assets/66e5e330-4cfa-4b0b-96f6-cb63a6cc362e" />

<img width="880" height="319" alt="image" src="https://github.com/user-attachments/assets/0b54bfed-f1e7-4784-bf88-d5ce9f5a6ea9" />

<img width="965" height="355" alt="image" src="https://github.com/user-attachments/assets/558065db-f652-45ab-8ee4-a93e5ff248cd" />

<img width="962" height="314" alt="image" src="https://github.com/user-attachments/assets/a4c4141e-91df-4cc5-9c3d-4fa3345cf8d4" />



## Author

Developed as part of a Java console project for learning **Object-Oriented Programming and system design concepts**.
