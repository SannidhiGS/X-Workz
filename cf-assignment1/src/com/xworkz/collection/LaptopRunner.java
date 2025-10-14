package com.xworkz.collection;

import java.util.ArrayList;
import java.util.List;

public class LaptopRunner {
    public static void main(String[] args) {

        Laptop laptop1 = new Laptop(1, "Dell", "XPS 13");
        Laptop laptop2 = new Laptop(2, "HP", "Spectre x360");
        Laptop laptop3 = new Laptop(3, "Apple", "MacBook Air M2");
        Laptop laptop4 = new Laptop(4, "Apple", "MacBook Pro M2");
        Laptop laptop5 = new Laptop(5, "Lenovo", "ThinkPad X1 Carbon");
        Laptop laptop6 = new Laptop(6, "Asus", "ZenBook 14");
        Laptop laptop7 = new Laptop(7, "Acer", "Swift 3");
        Laptop laptop8 = new Laptop(8, "MSI", "Prestige 15");
        Laptop laptop9 = new Laptop(9, "Microsoft", "Surface Laptop 5");
        Laptop laptop10 = new Laptop(10, "Razer", "Blade 15");
        Laptop laptop11 = new Laptop(11, "Dell", "Inspiron 15");
        Laptop laptop12 = new Laptop(12, "HP", "Pavilion 14");
        Laptop laptop13 = new Laptop(13, "Lenovo", "Yoga 9i");
        Laptop laptop14 = new Laptop(14, "Asus", "ROG Strix");
        Laptop laptop15 = new Laptop(15, "Acer", "Predator Helios 300");
        Laptop laptop16 = new Laptop(16, "MSI", "GF63 Thin");
        Laptop laptop17 = new Laptop(17, "Apple", "MacBook Pro 16");
        Laptop laptop18 = new Laptop(18, "Dell", "Alienware m15");
        Laptop laptop19 = new Laptop(19, "HP", "Omen 16");
        Laptop laptop20 = new Laptop(20, "Lenovo", "Legion 5");

        List<Laptop> laptops = new ArrayList<>();
        laptops.add(laptop1);
        laptops.add(laptop2);
        laptops.add(laptop3);
        laptops.add(laptop4);
        laptops.add(laptop5);
        laptops.add(laptop6);
        laptops.add(laptop7);
        laptops.add(laptop8);
        laptops.add(laptop9);
        laptops.add(laptop10);
        laptops.add(laptop11);
        laptops.add(laptop12);
        laptops.add(laptop13);
        laptops.add(laptop14);
        laptops.add(laptop15);
        laptops.add(laptop16);
        laptops.add(laptop17);
        laptops.add(laptop18);
        laptops.add(laptop19);
        laptops.add(laptop20);

        for (Laptop laptop : laptops) {
            System.out.println(laptop);
        }
    }
}
