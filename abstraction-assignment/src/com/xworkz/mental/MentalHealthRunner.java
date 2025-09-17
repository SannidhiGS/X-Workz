package com.xworkz.mental;

import com.xworkz.mental.impl.CalmAppImpl;

public class MentalHealthRunner {
    public static void main(String[] args) {
        MentalHealthTracker tracker = new CalmAppImpl();
        tracker.startMeditation();
        tracker.logMood();
        tracker.viewStats();
    }
}
