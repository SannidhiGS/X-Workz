// File: UdemyCourseImpl.java
package com.xworkz.course.impl;

import com.xworkz.course.OnlineCourse;

public class UdemyCourseImpl implements OnlineCourse {

    @Override
    public void startCourse() {
        System.out.println("Starting course on Udemy...");
    }

    @Override
    public void submitQuiz() {
        System.out.println("Submitting quiz on Udemy...");
    }

    @Override
    public void getCertificate() {
        System.out.println("Getting certificate from Udemy...");
    }
}
