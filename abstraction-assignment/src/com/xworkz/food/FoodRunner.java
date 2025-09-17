// File: FoodRunner.java
package com.xworkz.food;

import com.xworkz.food.impl.SwiggyImpl;

public class FoodRunner {
    public static void main(String[] args) {
        FoodDelivery delivery = new SwiggyImpl();
        delivery.orderFood();
        delivery.trackOrder();
        delivery.cancelOrder();
    }
}
