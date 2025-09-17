package com.xworkz.card.impl;

import com.xworkz.card.PublicTransportCard;

public class MetroCardImpl implements PublicTransportCard {

    @Override
    public void tapCard() {
        System.out.println("Tapping MetroCard...");
    }

    @Override
    public void rechargeCard() {
        System.out.println("Recharging MetroCard...");
    }

    @Override
    public void viewBalance() {
        System.out.println("Viewing balance on MetroCard...");
    }
}
