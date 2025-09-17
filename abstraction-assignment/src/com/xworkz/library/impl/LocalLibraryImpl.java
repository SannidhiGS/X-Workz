package com.xworkz.library.impl;

import com.xworkz.library.LibrarySystem;

public class LocalLibraryImpl implements LibrarySystem {

    @Override
    public void borrowBook() {
        System.out.println("Borrowing a book from Local Library...");
    }

    @Override
    public void returnBook() {
        System.out.println("Returning a book to Local Library...");
    }

    @Override
    public void checkDueDate() {
        System.out.println("Checking due date of borrowed book in Local Library...");
    }
}
