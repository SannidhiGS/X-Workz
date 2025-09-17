package com.xworkz.ac;

public class WindowAC implements AirConditioner {

    @Override
    public void turnOn() {
        System.out.println("Window AC: Turning on the AC.");
    }

    @Override
    public void turnOff() {
        System.out.println("Window AC: Turning off the AC.");
    }

    @Override
    public void setCoolingMode() {
        System.out.println("Window AC: Setting cooling mode to medium.");
    }
}
