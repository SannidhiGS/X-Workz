package com.xworkz.refrigerator.impl;

import com.xworkz.refrigerator.Refrigerator;

public class LGImpl implements Refrigerator {

    @Override
    public void setTemperature() {
        System.out.println("Set the temperature");
    }

    @Override
    public void defrost() {
        System.out.println("Defrost if you want");
    }

    @Override
    public void lockDoor() {
        System.out.println("Lock the door");
    }
}
