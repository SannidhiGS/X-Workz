package com.xworkz.ac;

public class SplitAC implements AirConditioner {

    @Override
    public void turnOn() {
        System.out.println("Split AC: Turning on with remote control.");
    }

    @Override
    public void turnOff() {
        System.out.println("Split AC: Turning off with remote control.");
    }

    @Override
    public void setCoolingMode() {
        System.out.println("Split AC: Setting cooling mode to auto and energy-saving.");
    }
}
