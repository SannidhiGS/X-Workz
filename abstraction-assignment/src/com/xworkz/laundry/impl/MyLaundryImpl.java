package com.xworkz.laundry.impl;

public class MyLaundryImpl implements Laundry {
    @Override
    public void collectCloth() {
        System.out.println("Collect the cloth from the customer");
    }

    @Override
    public void washCloth() {
        System.out.println("Wash the cloth");
    }

    @Override
    public void deliverCloth() {
        System.out.println("Deliver the cloth");
    }
}
