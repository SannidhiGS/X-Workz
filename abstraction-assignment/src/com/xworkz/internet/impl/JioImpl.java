package com.xworkz.internet.impl;

import com.xworkz.internet.Internet;

public class JioImpl implements Internet {
    @Override
    public void connect() {
        System.out.println("Connet to the internet");
    }

    @Override
    public void resetRouter() {
        System.out.println("Connect to the reset");
    }

    @Override
    public void checkSpeed() {
        System.out.println("Connect to the check speed");
    }
}
