package com.xworkz.card;

import com.xworkz.card.impl.MetroCardImpl;

public class CardRunner {
    public static void main(String[] args) {
        PublicTransportCard card = new MetroCardImpl();
        card.tapCard();
        card.rechargeCard();
        card.viewBalance();
    }
}
