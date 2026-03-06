package com.book.main;

import com.book.dao.LibraryDAO;
import com.book.service.LibraryService;

import java.util.Scanner;

public class LibraryMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        LibraryDAO dao = new LibraryDAO();
        LibraryService service = new LibraryService(dao);

        int choice;

        do {

            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Add Book");
            System.out.println("2. Register Member");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. Search Book");
            System.out.println("6. Member Report");
            System.out.println("7. Book Report");
            System.out.println("8. Top Borrowers");
            System.out.println("9. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Book ID: ");
                    int bookId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();

                    System.out.print("Enter Number of Copies: ");
                    int copies = sc.nextInt();

                    service.addBook(bookId, title, author, copies);
                    break;

                case 2:
                    System.out.print("Enter Member ID: ");
                    int memberId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Member Name: ");
                    String name = sc.nextLine();

                    service.registerMember(memberId, name);
                    break;

                case 3:
                    System.out.print("Enter Member ID: ");
                    int mId = sc.nextInt();

                    System.out.print("Enter Book ID: ");
                    int bId = sc.nextInt();

                    service.borrowBook(mId, bId);
                    break;

                case 4:
                    System.out.print("Enter Member ID: ");
                    int rmId = sc.nextInt();

                    System.out.print("Enter Book ID: ");
                    int rbId = sc.nextInt();

                    service.returnBook(rmId, rbId);
                    break;

                case 5:
                    sc.nextLine();
                    System.out.print("Enter keyword (title or author): ");
                    String keyword = sc.nextLine();

                    service.searchBook(keyword);
                    break;

                case 6:
                    System.out.print("Enter Member ID: ");
                    int reportMember = sc.nextInt();

                    service.memberReport(reportMember);
                    break;

                case 7:
                    System.out.print("Enter Book ID: ");
                    int reportBook = sc.nextInt();

                    service.bookReport(reportBook);
                    break;

                case 8:
                    service.topBorrowers();
                    break;

                case 9:
                    System.out.println("Thank you for using Library Management System");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 9);

        sc.close();
    }
}