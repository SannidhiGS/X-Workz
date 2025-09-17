package com.xworkz.heartrate.impl;

import com.xworkz.heartrate.HeartRateMonitor;

public class MiBandHRImpl implements HeartRateMonitor {

    @Override
    public void startMonitoring() {
        System.out.println("Starting heart rate monitoring with Mi Band...");
    }

    @Override
    public void viewPulse() {
        System.out.println("Viewing pulse in Mi Band...");
    }

    @Override
    public void syncData() {
        System.out.println("Syncing heart rate data in Mi Band...");
    }
}
