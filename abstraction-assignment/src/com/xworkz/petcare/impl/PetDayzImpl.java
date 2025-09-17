package com.xworkz.petcare.impl;

import com.xworkz.petcare.PettCare;

public class PetDayzImpl implements PettCare {
    @Override
    public void feedPet() {
        System.out.println("Feed the pet");
    }

    @Override
    public void walkPet() {
        System.out.println("make the pet to walk");
    }

    @Override
    public void groomPet() {
        System.out.println("Groom the pet");
    }
}
