// File: EvernoteImpl.java
package com.xworkz.notes.impl;

import com.xworkz.notes.NoteTakingApp;

public class EvernoteImpl implements NoteTakingApp {

    @Override
    public void addNote() {
        System.out.println("Adding a new note in Evernote...");
    }

    @Override
    public void editNote() {
        System.out.println("Editing an existing note in Evernote...");
    }

    @Override
    public void deleteNote() {
        System.out.println("Deleting a note in Evernote...");
    }
}
