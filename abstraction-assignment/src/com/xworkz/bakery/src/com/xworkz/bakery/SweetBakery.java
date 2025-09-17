package com.xworkz.bakery;

public class SweetBakery implements Bakery {

    @Override
    public void bakeBread() {
        System.out.println("Sweet Bakery: Baking fresh whole wheat bread.");
    }

    @Override
    public void bakeCake() {
        System.out.println("Sweet Bakery: Baking chocolate and vanilla cakes.");
    }

    @Override
    public void packItems() {
        System.out.println("Sweet Bakery: Packing bread and cakes in eco-friendly boxes.");
    }
}

