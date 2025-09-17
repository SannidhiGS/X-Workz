package com.xworkz.exercise;

import com.xworkz.exercise.impl.FitnessImpl;

public class ExerciseRunner {
    public static void main(String[] args) {
        ExerciseTracker exerciseTracker=new FitnessImpl();
        exerciseTracker.startWorkout();
        exerciseTracker.trackSteps();
        exerciseTracker.logCalories();
    }
}
