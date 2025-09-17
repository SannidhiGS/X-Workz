// File: NoteRunner.java
package com.xworkz.notes;

import com.xworkz.notes.impl.EvernoteImpl;

public class NoteRunner {
    public static void main(String[] args) {
        com.xworkz.notes.NoteTakingApp app = new EvernoteImpl();
        app.addNote();
        app.editNote();
        app.deleteNote();
    }
}
