package com.xworkz.fitness.impl;

import com.xworkz.fitness.FitnessApp;

public class NikeTrainingImpl implements FitnessApp {

    @Override
    public void startWorkout() {
        System.out.println("Starting workout in Nike Training app...");
    }

    @Override
    public void setGoal() {
        System.out.println("Setting fitness goal in Nike Training app...");
    }

    @Override
    public void trackProgress() {
        System.out.println("Tracking progress in Nike Training app...");
    }
}
