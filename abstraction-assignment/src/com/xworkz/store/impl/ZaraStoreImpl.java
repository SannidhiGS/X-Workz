// File: ZaraStoreImpl.java
package com.xworkz.store.impl;

import com.xworkz.store.ClothingStore;

public class ZaraStoreImpl implements ClothingStore {

    @Override
    public void selectClothes() {
        System.out.println("Selecting clothes at Zara store...");
    }

    @Override
    public void tryClothes() {
        System.out.println("Trying on clothes at Zara store...");
    }

    @Override
    public void buyClothes() {
        System.out.println("Buying clothes from Zara store...");
    }
}
