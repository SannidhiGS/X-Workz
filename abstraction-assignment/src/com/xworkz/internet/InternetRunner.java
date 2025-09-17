package com.xworkz.internet;

import com.xworkz.internet.impl.JioImpl;

public class InternetRunner {
    public static void main(String[] args) {
        Internet internet=new JioImpl();
        internet.connect();
        internet.resetRouter();
        internet.checkSpeed();
    }
}
