package com.xworkz.alaram;

import com.xworkz.alaram.impl.AlaramImpl;

public class AlaramRunner {
    public static void main(String[] args) {
        Alaram alaram=new AlaramImpl();
        alaram.setAlarm();
        alaram.snooze();
        alaram.turnOffAlarm();
    }
}
