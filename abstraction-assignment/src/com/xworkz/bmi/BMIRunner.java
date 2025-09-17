package com.xworkz.bmi;

import com.xworkz.bmi.impl.FitTrackBMIImpl;

public class BMIRunner {
    public static void main(String[] args) {
        BMITracker tracker = new FitTrackBMIImpl();
        tracker.inputHeightWeight();
        tracker.calculateBMI();
        tracker.saveReport();
    }
}
