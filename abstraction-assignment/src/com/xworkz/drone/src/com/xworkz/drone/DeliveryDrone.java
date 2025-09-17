package com.xworkz.drone;

public class DeliveryDrone implements Drone {

    @Override
    public void takeOff() {
        System.out.println("Delivery Drone: Taking off to deliver package.");
    }

    @Override
    public void land() {
        System.out.println("Delivery Drone: Landing at customer location.");
    }

    @Override
    public void capturePhoto() {
        System.out.println("Delivery Drone: Capturing photo of delivery drop point.");
    }
}
