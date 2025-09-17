package com.xworkz.water;

import com.xworkz.water.impl.HydroAppImpl;

public class WaterRunner {
    public static void main(String[] args) {
        WaterIntakeTracker tracker = new HydroAppImpl();
        tracker.logGlass();
        tracker.setGoal();
        tracker.viewDailyIntake();
    }
}
