package com.xworkz.sleep.impl;

import com.xworkz.sleep.SleepMonitor;

public class SleepCycleImpl implements SleepMonitor {

    @Override
    public void startSleep() {
        System.out.println("Starting sleep tracking in SleepCycle app...");
    }

    @Override
    public void stopSleep() {
        System.out.println("Stopping sleep tracking in SleepCycle app...");
    }

    @Override
    public void analyzeSleep() {
        System.out.println("Analyzing sleep data in SleepCycle app...");
    }
}
