package com.xworkz.laundry;

import com.xworkz.laundry.impl.Laundry;
import com.xworkz.laundry.impl.MyLaundryImpl;

public class LaundryRunner {
    public static void main(String[] args) {
        Laundry laundry=new MyLaundryImpl();
        laundry.collectCloth();
        laundry.washCloth();
        laundry.deliverCloth();
    }
}
