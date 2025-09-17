package com.xworkz.bakery;

public class BakeryRunner {
    public static void main(String[] args) {

        Bakery sweetBakery = new SweetBakery();
        Bakery healthyBakery = new HealthyBakery();

        System.out.println("=== Sweet Bakery ===");
        sweetBakery.bakeBread();
        sweetBakery.bakeCake();
        sweetBakery.packItems();

        System.out.println("\n=== Healthy Bakery ===");
        healthyBakery.bakeBread();
        healthyBakery.bakeCake();
        healthyBakery.packItems();
    }
}

