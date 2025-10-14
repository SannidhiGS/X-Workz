package com.xworkz.collection;

import java.util.ArrayList;
import java.util.List;

public class MobileRunner {
    public static void main(String[] args) {

        Mobile mobile1 = new Mobile(1, "Samsung", "Galaxy S23");
        Mobile mobile2 = new Mobile(2, "Apple", "iPhone 15");
        Mobile mobile3 = new Mobile(3, "OnePlus", "11 Pro");
        Mobile mobile4 = new Mobile(4, "Xiaomi", "Redmi Note 13");
        Mobile mobile5 = new Mobile(5, "Realme", "Narzo 60X");
        Mobile mobile6 = new Mobile(6, "Oppo", "Reno 10");
        Mobile mobile7 = new Mobile(7, "Vivo", "V27");
        Mobile mobile8 = new Mobile(8, "Motorola", "Edge 40");
        Mobile mobile9 = new Mobile(9, "Google", "Pixel 8");
        Mobile mobile10 = new Mobile(10, "Samsung", "Galaxy A54");
        Mobile mobile11 = new Mobile(11, "Apple", "iPhone 14");
        Mobile mobile12 = new Mobile(12, "OnePlus", "10T");
        Mobile mobile13 = new Mobile(13, "Xiaomi", "Redmi 12C");
        Mobile mobile14 = new Mobile(14, "Realme", "GT Neo 6");
        Mobile mobile15 = new Mobile(15, "Oppo", "F21 Pro");
        Mobile mobile16 = new Mobile(16, "Vivo", "X90");
        Mobile mobile17 = new Mobile(17, "Motorola", "Moto G73");
        Mobile mobile18 = new Mobile(18, "Google", "Pixel 7a");
        Mobile mobile19 = new Mobile(19, "Samsung", "Galaxy Z Flip5");
        Mobile mobile20 = new Mobile(20, "Apple", "iPhone SE");

        List<Mobile> mobiles = new ArrayList<>();
        mobiles.add(mobile1);
        mobiles.add(mobile2);
        mobiles.add(mobile3);
        mobiles.add(mobile4);
        mobiles.add(mobile5);
        mobiles.add(mobile6);
        mobiles.add(mobile7);
        mobiles.add(mobile8);
        mobiles.add(mobile9);
        mobiles.add(mobile10);
        mobiles.add(mobile11);
        mobiles.add(mobile12);
        mobiles.add(mobile13);
        mobiles.add(mobile14);
        mobiles.add(mobile15);
        mobiles.add(mobile16);
        mobiles.add(mobile17);
        mobiles.add(mobile18);
        mobiles.add(mobile19);
        mobiles.add(mobile20);

        for (Mobile mobile : mobiles) {
            System.out.println(mobile);
        }
    }
}
