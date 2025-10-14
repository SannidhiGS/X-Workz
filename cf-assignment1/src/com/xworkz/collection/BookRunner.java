package com.xworkz.collection;

import java.util.ArrayList;
import java.util.List;

public class BookRunner {
    public static void main(String[] args) {

        // Creating individual book objects
        Book book1 = new Book(1, "The Alchemist");
        Book book2 = new Book(2, "Atomic Habits");
        Book book3 = new Book(3, "Harry Potter");
        Book book4 = new Book(4, "Rich Dad Poor Dad");
        Book book5 = new Book(5, "The Power of Now");
        Book book6 = new Book(6, "Think and Grow Rich");
        Book book7 = new Book(7, "The 7 Habits of Highly Effective People");
        Book book8 = new Book(8, "To Kill a Mockingbird");
        Book book9 = new Book(9, "1984");
        Book book10 = new Book(10, "The Great Gatsby");
        Book book11 = new Book(11, "The Catcher in the Rye");
        Book book12 = new Book(12, "Sapiens");
        Book book13 = new Book(13, "Educated");
        Book book14 = new Book(14, "Becoming");
        Book book15 = new Book(15, "The Subtle Art of Not Giving a F*ck");
        Book book16 = new Book(16, "The Silent Patient");
        Book book17 = new Book(17, "Normal People");
        Book book18 = new Book(18, "Little Fires Everywhere");
        Book book19 = new Book(19, "Where the Crawdads Sing");
        Book book20 = new Book(20, "Pride and Prejudice");

        // Creating the ArrayList (like 'mall' in ForumRunner)
        List<Book> library = new ArrayList<>();
        library.add(book1);
        library.add(book2);
        library.add(book3);
        library.add(book4);
        library.add(book5);
        library.add(book6);
        library.add(book7);
        library.add(book8);
        library.add(book9);
        library.add(book10);
        library.add(book11);
        library.add(book12);
        library.add(book13);
        library.add(book14);
        library.add(book15);
        library.add(book16);
        library.add(book17);
        library.add(book18);
        library.add(book19);
        library.add(book20);


        for (Book book : library) {
            System.out.println(book);
        }
    }
}
