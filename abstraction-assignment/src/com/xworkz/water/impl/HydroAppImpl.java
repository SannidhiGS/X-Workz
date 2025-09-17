package com.xworkz.water.impl;

import com.xworkz.water.WaterIntakeTracker;

public class HydroAppImpl implements WaterIntakeTracker {

    @Override
    public void logGlass() {
        System.out.println("Logging a glass of water in Hydro App...");
    }

    @Override
    public void setGoal() {
        System.out.println("Setting daily water intake goal in Hydro App...");
    }

    @Override
    public void viewDailyIntake() {
        System.out.println("Viewing daily water intake in Hydro App...");
    }
}
