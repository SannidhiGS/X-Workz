package com.xworkz.electric.impl;

import com.xworkz.electric.ElectricAppliance;

public class BajajImpl implements ElectricAppliance {

    @Override
    public void turnOn() {
        System.out.println("The light turned on");
    }

    @Override
    public void turnOff() {
        System.out.println("The light turned off");

    }

    @Override
    public void adjustSpeed() {
        System.out.println("Adjust the speed if you want");
    }
}
