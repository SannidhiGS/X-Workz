package com.xworkz.shopping;

import com.xworkz.shopping.impl.BigBasketImpl;

public class GroceryRunner {
    public static void main(String[] args) {
        Grocery grocery=new BigBasketImpl();
        grocery.bookItem();
        grocery.checkOut();
        grocery.traceOrder();
    }
}
