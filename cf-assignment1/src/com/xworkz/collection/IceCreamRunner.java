package com.xworkz.collection;

import java.util.ArrayList;
import java.util.List;

public class IceCreamRunner {
    public static void main(String[] args) {

        IceCream ice1 = new IceCream(1, "Vanilla");
        IceCream ice2 = new IceCream(2, "Chocolate");
        IceCream ice3 = new IceCream(3, "Strawberry");
        IceCream ice4 = new IceCream(4, "Mango");
        IceCream ice5 = new IceCream(5, "Butterscotch");
        IceCream ice6 = new IceCream(6, "Black Currant");
        IceCream ice7 = new IceCream(7, "Pistachio");
        IceCream ice8 = new IceCream(8, "Kesar Pista");
        IceCream ice9 = new IceCream(9, "Blueberry");
        IceCream ice10 = new IceCream(10, "Cookies & Cream");
        IceCream ice11 = new IceCream(11, "Rum Raisin");
        IceCream ice12 = new IceCream(12, "Coffee");
        IceCream ice13 = new IceCream(13, "Chocolate Chip");
        IceCream ice14 = new IceCream(14, "Caramel");
        IceCream ice15 = new IceCream(15, "Mint Chocolate");
        IceCream ice16 = new IceCream(16, "Stracciatella");
        IceCream ice17 = new IceCream(17, "Lemon Sorbet");
        IceCream ice18 = new IceCream(18, "Mochi Ice Cream");
        IceCream ice19 = new IceCream(19, "Brownie Blast");
        IceCream ice20 = new IceCream(20, "Hazelnut");

        List<IceCream> iceCreams = new ArrayList<>();
        iceCreams.add(ice1);
        iceCreams.add(ice2);
        iceCreams.add(ice3);
        iceCreams.add(ice4);
        iceCreams.add(ice5);
        iceCreams.add(ice6);
        iceCreams.add(ice7);
        iceCreams.add(ice8);
        iceCreams.add(ice9);
        iceCreams.add(ice10);
        iceCreams.add(ice11);
        iceCreams.add(ice12);
        iceCreams.add(ice13);
        iceCreams.add(ice14);
        iceCreams.add(ice15);
        iceCreams.add(ice16);
        iceCreams.add(ice17);
        iceCreams.add(ice18);
        iceCreams.add(ice19);
        iceCreams.add(ice20);

        for (IceCream ice : iceCreams) {
            System.out.println(ice);
        }
    }
}
