package com.xworkz.home.impl;

import com.xworkz.home.HomeSecurity;

public class CcGImpl implements HomeSecurity {
    @Override
    public void armSystem() {
        System.out.println("Arm system");
    }

    @Override
    public void disarmSystem() {
        System.out.println("disarm system");
    }

    @Override
    public void triggerAlarm() {
        System.out.println("Trigger the alarm");
    }
}
