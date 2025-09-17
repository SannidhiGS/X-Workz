package com.xworkz.ebook.impl;

import com.xworkz.ebook.EbookReader;

public class KindleReaderImpl implements EbookReader {

    @Override
    public void openBook() {
        System.out.println("Opening a book in Kindle Reader...");
    }

    @Override
    public void bookmarkPage() {
        System.out.println("Bookmarking a page in Kindle Reader...");
    }

    @Override
    public void highlightText() {
        System.out.println("Highlighting text in Kindle Reader...");
    }
}
