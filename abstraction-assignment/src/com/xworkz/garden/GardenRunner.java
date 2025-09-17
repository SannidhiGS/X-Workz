package com.xworkz.garden;

import com.xworkz.garden.impl.GrowGreenImpl;

public class GardenRunner {
    public static void main(String[] args) {
        GardenoApp gardenoApp=new GrowGreenImpl();
        gardenoApp.waterPlants();
        gardenoApp.trimHedge();
        gardenoApp.setPlants();
    }
}
