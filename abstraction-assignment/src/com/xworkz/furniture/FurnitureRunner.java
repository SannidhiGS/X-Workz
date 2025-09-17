package com.xworkz.furniture;

import com.xworkz.furniture.impl.IkeaImpl;

public class FurnitureRunner {
    public static void main(String[] args) {
        Furniture furniture=new IkeaImpl();
        furniture.repair();
        furniture.assemble();
        furniture.relocate();
    }
}
