package com.xworkz.coffe;

public class DripCoffeeMachine implements CoffeeMachine {

    @Override
    public void brewCoffee() {
        System.out.println("Drip Coffee Machine: Brewing regular drip coffee.");
    }

    @Override
    public void addMilk() {
        System.out.println("Drip Coffee Machine: Adding milk as per preference.");
    }

    @Override
    public void cleanMachine() {
        System.out.println("Drip Coffee Machine: Cleaning drip coffee machine after use.");
    }
}
