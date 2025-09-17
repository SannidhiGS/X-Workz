// File: StoreRunner.java
package com.xworkz.store;

import com.xworkz.store.impl.ZaraStoreImpl;

public class StoreRunner {
    public static void main(String[] args) {
        ClothingStore store = new ZaraStoreImpl();
        store.selectClothes();
        store.tryClothes();
        store.buyClothes();
    }
}
