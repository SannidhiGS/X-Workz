package com.xworkz.light;

import com.xworkz.light.impl.SyskaImpl;

public class LightRunner {
    public static void main(String[] args) {
        LightControl lightControl=new SyskaImpl();
        lightControl.turnOn();
        lightControl.turnOff();
        lightControl.controlSpeed();
    }


}
