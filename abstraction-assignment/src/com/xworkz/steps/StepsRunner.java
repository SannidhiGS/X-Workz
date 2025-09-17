package com.xworkz.steps;

import com.xworkz.steps.impl.GoogleFitStepsImpl;

public class StepsRunner {
    public static void main(String[] args) {
        StepsCounter counter = new GoogleFitStepsImpl();
        counter.startTracking();
        counter.resetCount();
        counter.viewSteps();
    }
}
