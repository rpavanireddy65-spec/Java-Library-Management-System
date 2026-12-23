# 📚 Library Management System

## Project Description

The Library Management System is a Java-based application
designed to manage books, members, and borrowing activities.

It allows users to add books, search books, issue books,
return books, check overdue books, and sort records.

The application uses Java Object-Oriented Programming
concepts and file handling to store information permanently.

## Features

- Add new books.
- Add library members.
- Search books by title or author.
- Case-insensitive searching.
- Issue books to members.
- Return borrowed books.
- Calculate 14-day loan periods.
- List overdue books.
- Sort books alphabetically by title.
- Sort borrowed books by due date.
- Save and load library records using files.

## Technologies Used

- Java
- OOP Concepts
- HashMap
- ArrayList
- LocalDate
- Comparator
- File Handling
- CSV Files

## Project Structure

LibraryManagementSystem/

├── Book.java

├── Member.java

├── Library.java

├── Main.java

├── books.csv

├── members.csv

├── loans.csv

├── expected_checks.md

└── README.md

## Requirements

- Java JDK 8 or above.
- VS Code / IntelliJ IDEA / Eclipse.
- Basic knowledge of Java.

## How to Run

### Step 1: Open the project

Open the LibraryManagementSystem folder
in VS Code.

### Step 2: Compile Java files

javac Book.java Member.java Library.java Main.java

### Step 3: Run the application

java Main

## Data Storage

The application uses CSV files to store:

- books.csv - Book details.
- members.csv - Member details.
- loans.csv - Borrowing and due-date details.

## Loan Period

Each book can be borrowed for 14 days.

The application uses Java LocalDate to calculate
issue dates and due dates.

## Expected Outcome

A simple and efficient library management application
that helps manage books, members, and borrowing records.

## Author

Student Java Mini Project

## License

This project is created for educational purposes.
