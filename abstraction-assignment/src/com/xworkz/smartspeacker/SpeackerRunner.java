package com.xworkz.smartspeacker;

import com.xworkz.smartspeacker.impl.SmartSpeackerImpl;

public class SpeackerRunner {
    public static void main(String[] args) {
        SmartSpeacker smartSpeacker=new SmartSpeackerImpl();
        smartSpeacker.turnOn();
        smartSpeacker.turnOff();
        smartSpeacker.increaseVolume();
    }
}
