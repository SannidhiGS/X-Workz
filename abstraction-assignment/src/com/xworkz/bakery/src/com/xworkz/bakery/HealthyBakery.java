package com.xworkz.bakery;

public class HealthyBakery implements Bakery {

    @Override
    public void bakeBread() {
        System.out.println("Healthy Bakery: Baking multigrain and gluten-free bread.");
    }

    @Override
    public void bakeCake() {
        System.out.println("Healthy Bakery: Baking sugar-free and fruit cakes.");
    }

    @Override
    public void packItems() {
        System.out.println("Healthy Bakery: Packing items with nutrition labels and sealed packaging.");
    }
}

