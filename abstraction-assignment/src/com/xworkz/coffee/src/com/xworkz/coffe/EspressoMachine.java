package com.xworkz.coffe;

public class EspressoMachine implements CoffeeMachine {

    @Override
    public void brewCoffee() {
        System.out.println("Espresso Machine: Brewing strong espresso coffee.");
    }

    @Override
    public void addMilk() {
        System.out.println("Espresso Machine: Adding steamed milk for cappuccino.");
    }

    @Override
    public void cleanMachine() {
        System.out.println("Espresso Machine: Cleaning espresso machine after use.");
    }
}
