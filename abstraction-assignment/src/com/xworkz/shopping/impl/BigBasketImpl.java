package com.xworkz.shopping.impl;

import com.xworkz.shopping.Grocery;

public class BigBasketImpl implements Grocery {
    @Override
    public void bookItem() {
        System.out.println("Book the item");
    }

    @Override
    public void checkOut() {
        System.out.println("Check for the item");
    }

    @Override
    public void traceOrder() {
        System.out.println("Trace the order");
    }
}
