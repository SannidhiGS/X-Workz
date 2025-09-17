package com.xworkz.yoga.impl;

import com.xworkz.yoga.YogaSession;

public class DailyYogaImpl implements YogaSession {

    @Override
    public void startSession() {
        System.out.println("Starting yoga session in DailyYoga app...");
    }

    @Override
    public void changeDifficulty() {
        System.out.println("Changing difficulty in DailyYoga app...");
    }

    @Override
    public void logFeedback() {
        System.out.println("Logging feedback in DailyYoga app...");
    }
}
