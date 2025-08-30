package com.nt.books;

public class Book {
    private String title;
    private String author;

    // Setters
    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    // Display method
    public void displayBook() {
        System.out.println("📖 Title: " + title + ", Author: " + author);
    }
}