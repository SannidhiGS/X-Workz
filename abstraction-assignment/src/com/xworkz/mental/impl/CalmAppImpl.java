package com.xworkz.mental.impl;

import com.xworkz.mental.MentalHealthTracker;

public class CalmAppImpl implements MentalHealthTracker {

    @Override
    public void startMeditation() {
        System.out.println("Starting meditation in Calm App...");
    }

    @Override
    public void logMood() {
        System.out.println("Logging mood in Calm App...");
    }

    @Override
    public void viewStats() {
        System.out.println("Viewing stats in Calm App...");
    }
}
