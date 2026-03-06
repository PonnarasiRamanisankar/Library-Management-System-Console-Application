package com.book.dao;

import java.util.*;
import com.book.model.*;
 

public class LibraryDAO {

    private Map<Integer, Book> books = new HashMap<>();
    private Map<Integer, Member> members = new HashMap<>();

    public void addBook(Book book) {
        books.put(book.getBookId(), book);
    }

    public void addMember(Member member) {
        members.put(member.getMemberId(), member);
    }

    public Book getBook(int id) {
        return books.get(id);
    }

    public Member getMember(int id) {
        return members.get(id);
    }

    public Collection<Book> getAllBooks() {
        return books.values();
    }

    public Collection<Member> getAllMembers() {
        return members.values();
    }
}