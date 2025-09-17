// File: SwiggyImpl.java
package com.xworkz.food.impl;

import com.xworkz.food.FoodDelivery;

public class SwiggyImpl implements FoodDelivery {

    @Override
    public void orderFood() {
        System.out.println("Ordering food using Swiggy...");
    }

    @Override
    public void trackOrder() {
        System.out.println("Tracking food order in Swiggy...");
    }

    @Override
    public void cancelOrder() {
        System.out.println("Cancelling food order in Swiggy...");
    }
}
