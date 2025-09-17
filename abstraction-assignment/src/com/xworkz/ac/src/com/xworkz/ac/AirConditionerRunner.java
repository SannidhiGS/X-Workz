package com.xworkz.ac;

public class AirConditionerRunner {
    public static void main(String[] args) {

        AirConditioner windowAC = new WindowAC();
        AirConditioner splitAC = new SplitAC();

        System.out.println("=== Window AC ===");
        windowAC.turnOn();
        windowAC.setCoolingMode();
        windowAC.turnOff();

        System.out.println("\n=== Split AC ===");
        splitAC.turnOn();
        splitAC.setCoolingMode();
        splitAC.turnOff();
    }
}
