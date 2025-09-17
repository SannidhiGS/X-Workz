package com.xworkz.insurance.impl;

import com.xworkz.insurance.HealthInsurance;

public class StarHealthImpl implements HealthInsurance {

    @Override
    public void checkCoverage() {
        System.out.println("Checking coverage in Star Health Insurance...");
    }

    @Override
    public void fileClaim() {
        System.out.println("Filing claim in Star Health Insurance...");
    }

    @Override
    public void renewPolicy() {
        System.out.println("Renewing policy in Star Health Insurance...");
    }
}
