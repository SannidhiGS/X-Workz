package com.xworkz.exercise.impl;

import com.xworkz.exercise.ExerciseTracker;

public class FitnessImpl implements ExerciseTracker {
    @Override
    public void startWorkout() {
        System.out.println("Start work out");
    }

    @Override
    public void logCalories() {
        System.out.println("Check Calories");
    }

    @Override
    public void trackSteps() {
        System.out.println("Track the steps");
    }
}
