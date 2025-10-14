package com.xworkz.collection;

import java.util.ArrayList;
import java.util.List;

public class AmazonRunner {
    public static void main(String[] args) {


        Amazon product1 = new Amazon(1, "Echo Dot");
        Amazon product2 = new Amazon(2, "Fire TV Stick");
        Amazon product3 = new Amazon(3, "Kindle Paperwhite");
        Amazon product4 = new Amazon(4, "Amazon Basics Headphones");
        Amazon product5 = new Amazon(5, "Ring Video Doorbell");
        Amazon product6 = new Amazon(6, "Fire Tablet");
        Amazon product7 = new Amazon(7, "Smart Plugs");
        Amazon product8 = new Amazon(8, "Echo Show");
        Amazon product9 = new Amazon(9, "Kindle Oasis");
        Amazon product10 = new Amazon(10, "Amazon Smart Lamp");
        Amazon product11 = new Amazon(11, "Amazon Fire HD 10");
        Amazon product12 = new Amazon(12, "AmazonBasics HDMI Cable");
        Amazon product13 = new Amazon(13, "Amazon Echo Flex");
        Amazon product14 = new Amazon(14, "Amazon Smart Thermostat");
        Amazon product15 = new Amazon(15, "AmazonBasics Power Bank");
        Amazon product16 = new Amazon(16, "Amazon Smart Camera");
        Amazon product17 = new Amazon(17, "Amazon Echo Auto");
        Amazon product18 = new Amazon(18, "Amazon Smart Plug Mini");
        Amazon product19 = new Amazon(19, "AmazonBasics Laptop Stand");
        Amazon product20 = new Amazon(20, "Amazon Fire TV Cube");


        List<Amazon> products = new ArrayList<>();
        products.add(product1);
        products.add(product2);
        products.add(product3);
        products.add(product4);
        products.add(product5);
        products.add(product6);
        products.add(product7);
        products.add(product8);
        products.add(product9);
        products.add(product10);
        products.add(product11);
        products.add(product12);
        products.add(product13);
        products.add(product14);
        products.add(product15);
        products.add(product16);
        products.add(product17);
        products.add(product18);
        products.add(product19);
        products.add(product20);

        for (Amazon product : products) {
            System.out.println(product);
        }
    }
}
