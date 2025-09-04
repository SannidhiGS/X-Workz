package com.xworkz.shoppingmall;

import com.xworkz.shoppingmall.shop.Shop;

public class ShoppingMall {
    Shop[] shops = new Shop[13];
    int index;

    public boolean addShop(Shop shop) {
        boolean isValid = false;
        if (shop != null && index < shops.length) {
            shops[index++] = shop;
            isValid = true;
        } else {
            System.out.println("Shop is not valid or mall is full");
        }
        return isValid;
    }

    public void getAllShopDetails() {
        for (Shop shop : shops) {
            if (shop != null) {
                System.out.println("Shop Name: " + shop.getShopName());
            }
        }
    }
}
