package com.xworkz.garden.impl;

import com.xworkz.garden.GardenoApp;

public class GrowGreenImpl implements GardenoApp {
    @Override
    public void waterPlants() {
        System.out.println("Water the plants");
    }

    @Override
    public void trimHedge() {
        System.out.println("Trim the hedge");
    }

    @Override
    public void setPlants() {
        System.out.println("Set the plant");
    }
}
