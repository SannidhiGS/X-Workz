// File: GoogleClassroomImpl.java
package com.xworkz.homework.impl;

import com.xworkz.homework.HomeworkManager;

public class GoogleClassroomImpl implements HomeworkManager {

    @Override
    public void uploadHomework() {
        System.out.println("Uploading homework in Google Classroom...");
    }

    @Override
    public void checkDeadline() {
        System.out.println("Checking homework deadline in Google Classroom...");
    }

    @Override
    public void submitHomework() {
        System.out.println("Submitting homework in Google Classroom...");
    }
}
