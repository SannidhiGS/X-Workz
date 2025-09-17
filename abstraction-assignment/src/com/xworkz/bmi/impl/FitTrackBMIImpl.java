package com.xworkz.bmi.impl;

import com.xworkz.bmi.BMITracker;

public class FitTrackBMIImpl implements BMITracker {

    @Override
    public void inputHeightWeight() {
        System.out.println("Inputting height and weight in FitTrack BMI...");
    }

    @Override
    public void calculateBMI() {
        System.out.println("Calculating BMI in FitTrack BMI...");
    }

    @Override
    public void saveReport() {
        System.out.println("Saving BMI report in FitTrack BMI...");
    }
}
