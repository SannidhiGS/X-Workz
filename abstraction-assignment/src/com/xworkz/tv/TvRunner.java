package com.xworkz.tv;

import com.xworkz.tv.impl.SamsungImpl;

public class TvRunner {
    public static void main(String[] args) {
        TV tv=new SamsungImpl();
        tv.turnOn();
        tv.turnOff();
        tv.changeChannel();
    }
}
