package com.book.model;

import java.util.ArrayList;
import java.util.List;

public class Member {

    private int memberId;
    private String name;
    private List<BorrowRecord> borrowedBooks;
    private int totalBorrowed;

    public Member(int memberId, String name) {
        this.memberId = memberId;
        this.name = name;
        borrowedBooks = new ArrayList<>();
    }

    public int getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public List<BorrowRecord> getBorrowedBooks() {
        return borrowedBooks;
    }

    public int getTotalBorrowed() {
        return totalBorrowed;
    }

    public void increaseBorrowCount() {
        totalBorrowed++;
    }
}