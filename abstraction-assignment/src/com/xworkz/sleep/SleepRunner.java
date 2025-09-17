package com.xworkz.sleep;

import com.xworkz.sleep.impl.SleepCycleImpl;

public class SleepRunner {
    public static void main(String[] args) {
        SleepMonitor monitor = new SleepCycleImpl();
        monitor.startSleep();
        monitor.stopSleep();
        monitor.analyzeSleep();
    }
}
