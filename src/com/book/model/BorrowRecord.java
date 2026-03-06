package com.book.model;

import java.time.LocalDate;

public class BorrowRecord {

    private Book book;
    private LocalDate borrowDate;

    public BorrowRecord(Book book, LocalDate borrowDate) {
        this.book = book;
        this.borrowDate = borrowDate;
    }

    public Book getBook() {
        return book;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public LocalDate getDueDate() {
        return borrowDate.plusDays(14);
    }
}