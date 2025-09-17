package com.xworkz.electric;

import com.xworkz.electric.impl.BajajImpl;

public class ElectricApplianceRunner {
    public static void main(String[] args) {
        ElectricAppliance appliance=new BajajImpl();
        appliance.turnOff();
        appliance.turnOn();
        appliance.adjustSpeed();
    }
}
