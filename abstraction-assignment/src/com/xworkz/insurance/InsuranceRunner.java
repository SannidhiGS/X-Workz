package com.xworkz.insurance;

import com.xworkz.insurance.impl.StarHealthImpl;

public class InsuranceRunner {
    public static void main(String[] args) {
        HealthInsurance insurance = new StarHealthImpl();
        insurance.checkCoverage();
        insurance.fileClaim();
        insurance.renewPolicy();
    }
}
