package com.xworkz.steps.impl;

import com.xworkz.steps.StepsCounter;

public class GoogleFitStepsImpl implements StepsCounter {

    @Override
    public void startTracking() {
        System.out.println("Starting step tracking in Google Fit...");
    }

    @Override
    public void resetCount() {
        System.out.println("Resetting step count in Google Fit...");
    }

    @Override
    public void viewSteps() {
        System.out.println("Viewing steps in Google Fit...");
    }
}
