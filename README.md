# Library Management System Console Application

## Overview

    This project is a console based Library Management System developed using Java and Object Oriented Programming principles. The application simulates the core operations of a library and manages all data in memory without using any file system or database. It is designed as a menu driven program where users can perform different library operations through the console.
    The system allows a librarian to add books, register members, manage book borrowing and returns, search for books, and generate reports about members and books. The application ensures that each book and member has a unique identifier and follows the defined borrowing rules.
    The program follows a layered architecture with separate packages for models, data access, services, and the main application. This structure improves code readability, maintainability, and reusability while demonstrating proper use of Object Oriented Programming concepts such as classes, objects, encapsulation, and collections.

## Features

    ### Add Book
    The system allows the librarian to add new books with details such as book ID, title, author, and number of copies.
    ### Register Member
    New members can be registered with a unique member ID and name.
    ### Borrow Book
    Members can borrow books if copies are available. Each member can borrow a maximum of three books at a time and cannot borrow the same book more than once simultaneously. When a book is borrowed, the borrow date is recorded automatically.
    ### Return Book
    When a book is returned, the system checks whether the return is overdue. The allowed borrowing period is fourteen days. If the book is returned late, a fine is calculated based on the number of overdue days.
    ### Search Book
    Users can search for books using keywords from the title or author name. Partial keyword matching is supported.
    ### Member Report
    Displays all books currently borrowed by a specific member along with borrow date and due date.
    ### Book Report
    Shows the availability status of a specific book and lists the members who currently have the book borrowed.
    ### Top Borrowers
    Displays members sorted by the total number of books they have borrowed in descending order.

## Technologies Used
    Java is used as the programming language for this project. The system demonstrates Object Oriented Programming concepts and uses Java collections to manage data in memory.

## Project Structure
    The project is organized into multiple packages.
    model package contains classes representing the main entities such as books, members, and borrow records.
    dao package handles the storage and retrieval of data during program execution.
    service package contains the business logic for library operations.
    main package contains the entry point of the program and the console based menu interface.

## Purpose of the Project
    The purpose of this project is to demonstrate the implementation of Object Oriented Programming concepts and basic data management using Java collections. It helps in understanding layered architecture, modular programming, and console based application development.
    This project can be extended in the future by integrating a database, adding a graphical user interface, or implementing additional library features.

<img width="1358" height="746" alt="image" src="https://github.com/user-attachments/assets/a727d7e8-bb92-4fac-8fb2-5e0f58ec352c" />
<img width="1351" height="779" alt="image" src="https://github.com/user-attachments/assets/56ae4f8c-d5a4-404c-95c5-0cd4f1be15dc" />
<img width="1352" height="812" alt="image" src="https://github.com/user-attachments/assets/941a74bf-b3d0-4065-af78-8380d3ae8873" />
<img width="1351" height="818" alt="image" src="https://github.com/user-attachments/assets/b8df640d-179d-408c-a045-9c1b473f46a4" />
<img width="1356" height="821" alt="image" src="https://github.com/user-attachments/assets/003c9757-ba58-468e-92f2-1a12943969fa" />
<img width="1352" height="276" alt="image" src="https://github.com/user-attachments/assets/6995acac-967e-4c68-8b06-f9a1020a2159" />
