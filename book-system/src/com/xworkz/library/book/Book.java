package com.xworkz.library.book;

import constant.GENRE;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
public class Book {
    private int bookId;
    private String title;
    private String author;
    private String publisher;
    private GENRE genre;
    private int pages;
}
