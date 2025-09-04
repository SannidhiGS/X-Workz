package com.xworkz.shoppingmall;

import com.xworkz.shoppingmall.shop.Shop;

public class ShoppingMallRunner {
    public static void main(String[] args) {

        Shop shop1 = new Shop();
        shop1.setShopName("Clothing Store");

        Shop shop2 = new Shop();
        shop2.setShopName("Electronics Store");

        Shop shop3 = new Shop();
        shop3.setShopName("Footwear Store");

        Shop shop4 = new Shop();
        shop4.setShopName("Jewellery Shop");

        Shop shop5 = new Shop();
        shop5.setShopName("Cosmetics Store");

        Shop shop6 = new Shop();
        shop6.setShopName("Furniture Store");

        Shop shop7 = new Shop();
        shop7.setShopName("Sports Store");

        Shop shop8 = new Shop();
        shop8.setShopName("Toy Shop");

        Shop shop9 = new Shop();
        shop9.setShopName("Book Store");

        Shop shop10 = new Shop();
        shop10.setShopName("Home Appliances");

        Shop shop11 = new Shop();
        shop11.setShopName("Gift Shop");

        Shop shop12 = new Shop();
        shop12.setShopName("Stationery Shop");

        Shop shop13 = new Shop();
        shop13.setShopName("Supermarket");

        ShoppingMall mall = new ShoppingMall();

        mall.addShop(shop1);
        mall.addShop(shop2);
        mall.addShop(shop3);
        mall.addShop(shop4);
        mall.addShop(shop5);
        mall.addShop(shop6);
        mall.addShop(shop7);
        mall.addShop(shop8);
        mall.addShop(shop9);
        mall.addShop(shop10);
        mall.addShop(shop11);
        mall.addShop(shop12);
        mall.addShop(shop13);

        mall.getAllShopDetails();
    }
}
