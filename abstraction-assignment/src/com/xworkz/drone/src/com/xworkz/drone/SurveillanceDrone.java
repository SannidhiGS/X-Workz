package com.xworkz.drone;

public class SurveillanceDrone implements Drone {

    @Override
    public void takeOff() {
        System.out.println("Surveillance Drone: Taking off for security monitoring.");
    }

    @Override
    public void land() {
        System.out.println("Surveillance Drone: Landing safely after patrol.");
    }

    @Override
    public void capturePhoto() {
        System.out.println("Surveillance Drone: Capturing aerial photos for surveillance.");
    }
}
