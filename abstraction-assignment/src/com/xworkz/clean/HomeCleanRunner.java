package com.xworkz.clean;

import com.xworkz.clean.impl.PreetiHomeCleanImpl;

public class HomeCleanRunner {
    public static void main(String[] args) {
        HomeClean preetiHomeClean=new PreetiHomeCleanImpl();
        preetiHomeClean.bookCleaning();
        preetiHomeClean.cancelBooking();
        preetiHomeClean.rateService();
    }
}
