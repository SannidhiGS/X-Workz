package com.xworkz.coffe;

public class CoffeeMachineRunner {
    public static void main(String[] args) {

        CoffeeMachine espresso = new EspressoMachine();
        CoffeeMachine drip = new DripCoffeeMachine();

        System.out.println("=== Espresso Machine ===");
        espresso.brewCoffee();
        espresso.addMilk();
        espresso.cleanMachine();

        System.out.println("\n=== Drip Coffee Machine ===");
        drip.brewCoffee();
        drip.addMilk();
        drip.cleanMachine();
    }
}
