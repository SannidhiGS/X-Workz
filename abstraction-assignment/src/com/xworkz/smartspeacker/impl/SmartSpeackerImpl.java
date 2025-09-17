package com.xworkz.smartspeacker.impl;

import com.xworkz.smartspeacker.SmartSpeacker;
import com.xworkz.tv.impl.SamsungImpl;

public class SmartSpeackerImpl implements SmartSpeacker {
    @Override
    public void turnOn() {
        System.out.println("Turn on the speacker");
    }

    @Override
    public void increaseVolume() {
        System.out.println("Increase the volume");
    }

    @Override
    public void turnOff() {
        System.out.println("Turn off the volume");
    }
}
