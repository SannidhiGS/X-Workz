package com.xworkz.drone;

public class DroneRunner {
    public static void main(String[] args) {

        Drone surveillance = new SurveillanceDrone();
        Drone delivery = new DeliveryDrone();

        System.out.println("=== Surveillance Drone ===");
        surveillance.takeOff();
        surveillance.capturePhoto();
        surveillance.land();

        System.out.println("\n=== Delivery Drone ===");
        delivery.takeOff();
        delivery.capturePhoto();
        delivery.land();
    }
}

