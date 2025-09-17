package com.xworkz.fitness;

import com.xworkz.fitness.impl.NikeTrainingImpl;

public class FitnessRunner {
    public static void main(String[] args) {
        FitnessApp app = new NikeTrainingImpl();
        app.startWorkout();
        app.setGoal();
        app.trackProgress();
    }
}
