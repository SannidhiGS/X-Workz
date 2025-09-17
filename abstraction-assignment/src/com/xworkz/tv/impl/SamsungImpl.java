package com.xworkz.tv.impl;

import com.xworkz.tv.TV;

public class SamsungImpl implements TV {
    @Override
    public void turnOn() {
        System.out.println("Turn on the TV");
    }

    @Override
    public void changeChannel() {
        System.out.println("Change the Channel");
    }

    @Override
    public void turnOff() {
        System.out.println("Turn on the TV");
    }
}
