package com.xworkz.alaram.impl;

import com.xworkz.alaram.Alaram;

public class AlaramImpl implements Alaram {

    @Override
    public void setAlarm() {
        System.out.println("Set the alaram");
    }

    @Override
    public void snooze() {
        System.out.println("Snooze");
    }

    @Override
    public void turnOffAlarm() {
        System.out.println("Turn Off the alaram");
    }
}
