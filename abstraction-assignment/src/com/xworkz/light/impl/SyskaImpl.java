package com.xworkz.light.impl;

import com.xworkz.light.LightControl;

public class SyskaImpl implements LightControl
{
    @Override
    public void turnOn() {
        System.out.println("Turn on the light");
    }

    @Override
    public void turnOff() {
        System.out.println("Turn off the light");
    }

    @Override
    public void controlSpeed() {
        System.out.println("Control the speed");
    }
}
