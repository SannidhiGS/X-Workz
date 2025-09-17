package com.xworkz.ebook;

import com.xworkz.ebook.impl.KindleReaderImpl;

public class EbookRunner {
    public static void main(String[] args) {
        EbookReader reader = new KindleReaderImpl();
        reader.openBook();
        reader.bookmarkPage();
        reader.highlightText();
    }
}
