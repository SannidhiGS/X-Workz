package com.xworkz.cooking;

import com.xworkz.cooking.impl.PrestigeCookerImpl;

public class CookingApplianceRunner {
    public static void main(String[] args) {
        CookingAppliance appliance=new PrestigeCookerImpl();
        appliance.startCooking();
        appliance.releaseSteam();
        appliance.clean();
    }
}
