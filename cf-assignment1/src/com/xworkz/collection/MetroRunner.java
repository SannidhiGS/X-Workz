package com.xworkz.collection;

import java.util.ArrayList;
import java.util.List;

public class MetroRunner {
    public static void main(String[] args) {

        Metro metro1 = new Metro(1, "MG Road", "Purple Line");
        Metro metro2 = new Metro(2, "Cubbon Park", "Purple Line");
        Metro metro3 = new Metro(3, "Trinity", "Purple Line");
        Metro metro4 = new Metro(4, "Baiyappanahalli", "Purple Line");
        Metro metro5 = new Metro(5, "Indiranagar", "Purple Line");
        Metro metro6 = new Metro(6, "Hebbal", "Green Line");
        Metro metro7 = new Metro(7, "Yeshwantpur", "Green Line");
        Metro metro8 = new Metro(8, "Rajajinagar", "Green Line");
        Metro metro9 = new Metro(9, "Sampige Road", "Green Line");
        Metro metro10 = new Metro(10, "Peenya Industry", "Green Line");
        Metro metro11 = new Metro(11, "Majestic", "Purple & Green Line");
        Metro metro12 = new Metro(12, "Bengaluru City Railway Station", "Purple Line");
        Metro metro13 = new Metro(13, "Kengeri", "Purple Line");
        Metro metro14 = new Metro(14, "Banashankari", "Green Line");
        Metro metro15 = new Metro(15, "Electronic City", "Yellow Line");
        Metro metro16 = new Metro(16, "Silk Board", "Yellow Line");
        Metro metro17 = new Metro(17, "Bommanahalli", "Yellow Line");
        Metro metro18 = new Metro(18, "Challaghatta", "Yellow Line");
        Metro metro19 = new Metro(19, "Nagasandra", "Green Line");
        Metro metro20 = new Metro(20, "Raja Rajeshwari Nagar", "Green Line");

        List<Metro> metros = new ArrayList<>();
        metros.add(metro1);
        metros.add(metro2);
        metros.add(metro3);
        metros.add(metro4);
        metros.add(metro5);
        metros.add(metro6);
        metros.add(metro7);
        metros.add(metro8);
        metros.add(metro9);
        metros.add(metro10);
        metros.add(metro11);
        metros.add(metro12);
        metros.add(metro13);
        metros.add(metro14);
        metros.add(metro15);
        metros.add(metro16);
        metros.add(metro17);
        metros.add(metro18);
        metros.add(metro19);
        metros.add(metro20);

        for (Metro metro : metros) {
            System.out.println(metro);
        }
    }
}
