package com.xworkz.cooking.impl;

import com.xworkz.cooking.CookingAppliance;

public class PrestigeCookerImpl implements CookingAppliance {

    @Override
    public void startCooking() {
        System.out.println("The cooking started");
    }

    @Override
    public void releaseSteam() {
        System.out.println("The steam get released");
    }

    @Override
    public void clean() {
        System.out.println("clean the cooker now");
    }
}
