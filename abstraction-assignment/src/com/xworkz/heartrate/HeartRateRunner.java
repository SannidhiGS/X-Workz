package com.xworkz.heartrate;

import com.xworkz.heartrate.impl.MiBandHRImpl;

public class HeartRateRunner {
    public static void main(String[] args) {
        HeartRateMonitor monitor = new MiBandHRImpl();
        monitor.startMonitoring();
        monitor.viewPulse();
        monitor.syncData();
    }
}
