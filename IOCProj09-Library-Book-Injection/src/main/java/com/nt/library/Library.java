package com.nt.library;

import com.nt.books.Book;

public class Library {
    private Book book1;
    private Book book2;
    private Book book3;

    // Setters
    public void setBook1(Book book1) {
        this.book1 = book1;
    }

    public void setBook2(Book book2) {
        this.book2 = book2;
    }

    public void setBook3(Book book3) {
        this.book3 = book3;
    }

    // Display method
    public void displayBooks() {
        System.out.println("📚 Library contains:");
        book1.displayBook();
        book2.displayBook();
        book3.displayBook();
    }
}