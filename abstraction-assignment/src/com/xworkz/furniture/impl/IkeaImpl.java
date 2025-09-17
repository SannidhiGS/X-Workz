package com.xworkz.furniture.impl;

import com.xworkz.furniture.Furniture;

public class IkeaImpl implements Furniture {
    @Override
    public void assemble() {
        System.out.println("Assemle");
    }

    @Override
    public void repair() {
        System.out.println("Repair");
    }

    @Override
    public void relocate() {
        System.out.println("Relocate");
    }
}
