package com.xworkz.library;

import com.xworkz.library.impl.LocalLibraryImpl;

public class LibraryRunner {
    public static void main(String[] args) {
        LibrarySystem library = new LocalLibraryImpl();
        library.borrowBook();
        library.returnBook();
        library.checkDueDate();
    }
}
