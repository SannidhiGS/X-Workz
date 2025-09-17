package com.xworkz.learning.impl;

import com.xworkz.learning.LearningTracker;

public class KhanAcademyImpl implements LearningTracker {

    @Override
    public void trackProgress() {
        System.out.println("Tracking progress in Khan Academy...");
    }

    @Override
    public void reviewLesson() {
        System.out.println("Reviewing lesson in Khan Academy...");
    }

    @Override
    public void takeTest() {
        System.out.println("Taking test in Khan Academy...");
    }
}
