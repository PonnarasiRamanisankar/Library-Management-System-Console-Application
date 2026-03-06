package com.book.service;

import com.book.dao.LibraryDAO;
import com.book.model.Book;
import com.book.model.Member;
import com.book.model.BorrowRecord;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;

public class LibraryService {

    private LibraryDAO dao;

    public LibraryService(LibraryDAO dao) {
        this.dao = dao;
    }

    // Add Book
    public void addBook(int id, String title, String author, int copies) {

        if (dao.getBook(id) != null) {
            System.out.println("Book ID already exists.");
            return;
        }

        Book book = new Book(id, title, author, copies);
        dao.addBook(book);

        System.out.println("Book added successfully.");
    }

    // Register Member
    public void registerMember(int id, String name) {

        if (dao.getMember(id) != null) {
            System.out.println("Member ID already exists.");
            return;
        }

        Member member = new Member(id, name);
        dao.addMember(member);

        System.out.println("Member registered successfully.");
    }

    // Borrow Book
    public void borrowBook(int memberId, int bookId) {

        Member member = dao.getMember(memberId);
        Book book = dao.getBook(bookId);

        if (member == null) {
            System.out.println("Member not found.");
            return;
        }

        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        if (member.getBorrowedBooks().size() >= 3) {
            System.out.println("Member reached maximum borrow limit (3 books).");
            return;
        }

        for (BorrowRecord r : member.getBorrowedBooks()) {
            if (r.getBook().getBookId() == bookId) {
                System.out.println("Member already borrowed this book.");
                return;
            }
        }

        if (book.getAvailableCopies() <= 0) {
            System.out.println("No copies available.");
            return;
        }

        book.decreaseCopies();

        BorrowRecord record = new BorrowRecord(book, LocalDate.now());
        member.getBorrowedBooks().add(record);
        member.increaseBorrowCount();

        System.out.println("Book borrowed successfully.");
    }

    // Return Book
    public void returnBook(int memberId, int bookId) {

        Member member = dao.getMember(memberId);

        if (member == null) {
            System.out.println("Member not found.");
            return;
        }

        BorrowRecord record = null;

        for (BorrowRecord r : member.getBorrowedBooks()) {
            if (r.getBook().getBookId() == bookId) {
                record = r;
                break;
            }
        }

        if (record == null) {
            System.out.println("Book was not borrowed by this member.");
            return;
        }

        LocalDate today = LocalDate.now();
        long overdueDays = ChronoUnit.DAYS.between(record.getDueDate(), today);

        if (overdueDays > 0) {
            long fine = overdueDays * 2;
            System.out.println("Fine amount: Rs." + fine);
        } else {
            System.out.println("No fine.");
        }

        record.getBook().increaseCopies();
        member.getBorrowedBooks().remove(record);

        System.out.println("Book returned successfully.");
    }

    // Search Book
    public void searchBook(String keyword) {

        boolean found = false;

        for (Book b : dao.getAllBooks()) {

            if (b.getTitle().toLowerCase().contains(keyword.toLowerCase())
                    || b.getAuthor().toLowerCase().contains(keyword.toLowerCase())) {

                System.out.println(
                        "Book ID: " + b.getBookId() +
                        " | Title: " + b.getTitle() +
                        " | Author: " + b.getAuthor() +
                        " | Available Copies: " + b.getAvailableCopies());

                found = true;
            }
        }

        if (!found) {
            System.out.println("No books found for the given keyword.");
        }
    }

    // Member Report
    public void memberReport(int memberId) {

        Member member = dao.getMember(memberId);

        if (member == null) {
            System.out.println("Member not found.");
            return;
        }

        if (member.getBorrowedBooks().isEmpty()) {
            System.out.println("No books borrowed by this member.");
            return;
        }

        for (BorrowRecord r : member.getBorrowedBooks()) {

            System.out.println(
                    "Book: " + r.getBook().getTitle() +
                    " | Borrow Date: " + r.getBorrowDate() +
                    " | Due Date: " + r.getDueDate());
        }
    }

    // Book Report
    public void bookReport(int bookId) {

        Book book = dao.getBook(bookId);

        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        System.out.println("Available Copies: " + book.getAvailableCopies());

        boolean borrowed = false;

        for (Member m : dao.getAllMembers()) {
            for (BorrowRecord r : m.getBorrowedBooks()) {
                if (r.getBook().getBookId() == bookId) {
                    System.out.println("Borrowed by: " + m.getName());
                    borrowed = true;
                }
            }
        }

        if (!borrowed) {
            System.out.println("Currently not borrowed by anyone.");
        }
    }

    // Top Borrowers
    public void topBorrowers() {

        List<Member> members = new ArrayList<>(dao.getAllMembers());

        members.sort((a, b) -> b.getTotalBorrowed() - a.getTotalBorrowed());

        System.out.println("Top Borrowers:");

        for (Member m : members) {
            System.out.println(m.getName() + " | Total Borrowed: " + m.getTotalBorrowed());
        }
    }
}