package com.xworkz.collection;

import java.util.ArrayList;
import java.util.List;

public class ChocolateRunner {
    public static void main(String[] args) {

        Chocolate choco1 = new Chocolate(1, "Dairy Milk");
        Chocolate choco2 = new Chocolate(2, "Perk");
        Chocolate choco3 = new Chocolate(3, "KitKat");
        Chocolate choco4 = new Chocolate(4, "Munch");
        Chocolate choco5 = new Chocolate(5, "Bournville");
        Chocolate choco6 = new Chocolate(6, "5 Star");
        Chocolate choco7 = new Chocolate(7, "Snickers");
        Chocolate choco8 = new Chocolate(8, "Mars");
        Chocolate choco9 = new Chocolate(9, "Twix");
        Chocolate choco10 = new Chocolate(10, "Galaxy");
        Chocolate choco11 = new Chocolate(11, "Perk Wafer");
        Chocolate choco12 = new Chocolate(12, "Tango");
        Chocolate choco13 = new Chocolate(13, "Fivestar Crunch");
        Chocolate choco14 = new Chocolate(14, "Milky Bar");
        Chocolate choco15 = new Chocolate(15, "Eclairs");
        Chocolate choco16 = new Chocolate(16, "Munch Nut");
        Chocolate choco17 = new Chocolate(17, "Dairy Milk Silk");
        Chocolate choco18 = new Chocolate(18, "Perk Mini");
        Chocolate choco19 = new Chocolate(19, "KitKat Chunky");
        Chocolate choco20 = new Chocolate(20, "Bounty");

        List<Chocolate> chocolates = new ArrayList<>();
        chocolates.add(choco1);
        chocolates.add(choco2);
        chocolates.add(choco3);
        chocolates.add(choco4);
        chocolates.add(choco5);
        chocolates.add(choco6);
        chocolates.add(choco7);
        chocolates.add(choco8);
        chocolates.add(choco9);
        chocolates.add(choco10);
        chocolates.add(choco11);
        chocolates.add(choco12);
        chocolates.add(choco13);
        chocolates.add(choco14);
        chocolates.add(choco15);
        chocolates.add(choco16);
        chocolates.add(choco17);
        chocolates.add(choco18);
        chocolates.add(choco19);
        chocolates.add(choco20);

        for (Chocolate choco : chocolates) {
            System.out.println(choco);
        }
    }
}
